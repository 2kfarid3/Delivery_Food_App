package beu.edu.az.foodappmykotlin.service.order

import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.entity.Order
import beu.edu.az.foodappmykotlin.entity.OrderItem
import beu.edu.az.foodappmykotlin.enums.OrderStatus
import beu.edu.az.foodappmykotlin.exception.OrderNotFoundException
import beu.edu.az.foodappmykotlin.repository.OrderRepository
import beu.edu.az.foodappmykotlin.repository.ProductRepository
import beu.edu.az.foodappmykotlin.service.cart.CartService
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.time.LocalDateTime

@Service
class OrderService(private val orderRepository: OrderRepository,
                   private val productRepository: ProductRepository,
                   private val cartService: CartService): IOrderService {

    override fun placeOrder(userId: Long): Order {
        val cart = cartService.getCartByUserId(userId)
        val order = createOrder()
        // set OrderItems
        val orderItemList = createOrderItems(order, cart)
        order.orderItems = (HashSet(orderItemList))
        // set totalAmount
        val finalTotalAmount = calculateTotalAmount(orderItemList)
        order.totalAmount = finalTotalAmount
        // set user
        order.user = cart.user
        val savedOrder = orderRepository.save(order)
        // clear cart
        cart.id?.let { cartService.clearCart(it) }
        return savedOrder
    }

    private fun createOrder(): Order {
        val emptyOrderItems = mutableSetOf<OrderItem>()
        val order = Order(
            orderDate = LocalDateTime.now(),
            totalAmount = BigDecimal.ZERO,
            orderStatus = OrderStatus.PENDING,
            orderItems = emptyOrderItems
        )
        return order
    }

    private fun createOrderItems(order: Order, cart: Cart): MutableList<OrderItem> {
        val orderItems = mutableListOf<OrderItem>()

        cart.items.forEach { cartItem ->
            val product = cartItem.product

            if (product != null) {
                product.quantity -= cartItem.quantity
                productRepository.save(product)

                orderItems.add(
                    OrderItem(
                        order = order,
                        product = product,
                        quantity = cartItem.quantity,
                        price = cartItem.unitPrice
                    )
                )
            }
        }
        return orderItems
    }

    private fun calculateTotalAmount(orderItemList: MutableList<OrderItem>): BigDecimal {
        return orderItemList.stream().map { orderItem ->
            orderItem.price.multiply(BigDecimal(orderItem.quantity))
        }.reduce(BigDecimal.ZERO, BigDecimal::add)
    }

    override fun getOrder(orderId: Long): Order {
        return orderRepository.findById(orderId)
            .orElseThrow { OrderNotFoundException("Order not found for id $orderId") }
    }

    override fun getUserOrders(userId: Long): MutableList<Order> {
        return orderRepository.findByUserId(userId)
    }
}