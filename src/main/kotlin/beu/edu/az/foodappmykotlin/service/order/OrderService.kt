package beu.edu.az.foodappmykotlin.service.order

import beu.edu.az.foodappmykotlin.config.CustomConfig
import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.entity.Order
import beu.edu.az.foodappmykotlin.entity.OrderItem
import beu.edu.az.foodappmykotlin.enums.OrderStatus
import beu.edu.az.foodappmykotlin.exception.OrderNotFoundException
import beu.edu.az.foodappmykotlin.repository.CartRepository
import beu.edu.az.foodappmykotlin.repository.OrderRepository
import beu.edu.az.foodappmykotlin.repository.ProductRepository
import beu.edu.az.foodappmykotlin.service.cart.CartService
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.time.LocalDateTime

@Service
class OrderService(private val orderRepository: OrderRepository,
                   private val productRepository: ProductRepository,
                   private val cartService: CartService,
                   private val cartRepository: CartRepository,
                   private val customConfig: CustomConfig): IOrderService {

//    @PersistenceContext
//    lateinit var entityManager: EntityManager

    private val log: Logger = LoggerFactory.getLogger(OrderService::class.java)

    @Transactional
    override fun placeOrder(userId: Long): Order {
        try {
            log.info("Starting placeOrder for user: $userId")

            val cart = cartRepository.findCartByUserId(userId).get()

            log.info("Cart found for user: $userId, cart ID: ${cart.id}")

            var order = createOrder(cart)
            log.info("Order created, ID: ${order.orderId}")

            // set OrderItems
            var orderItemList = createOrderItems(order, cart)
            log.info("Order items created: ${orderItemList.size} items added")

            validateOrder(orderItemList)
            log.info("Max size is not exceeded!")


            order.orderItems.addAll(orderItemList)
            log.info("Order items set to order, total items: ${order.orderItems.size}")

            // set totalAmount
            var finalTotalAmount = calculateTotalAmount(orderItemList)
            checkMinAmount(finalTotalAmount)
            order.totalAmount = finalTotalAmount
            log.info("Total amount calculated: $finalTotalAmount")

            var savedOrder = orderRepository.save(order)
            //orderRepository.flush()
            log.info("Order saved to database, ID: $savedOrder")

            // clear cart
            log.info("Clearing cart with ID: ${cart.id}")
            cartService.clearCart(cart.id!!)

            log.info("Cart cleared for user: $userId")
            return savedOrder
        } catch (ex: Exception) {
            log.error("Error while placing order: ${ex.message}")
            throw ex
        }
    }


    private fun createOrder(cart: Cart): Order {
        var order = Order(
            orderDate = LocalDateTime.now(),
            totalAmount = BigDecimal.ZERO,
            orderStatus = OrderStatus.PENDING,
            user = cart.user
        )
        return order
    }

    fun createOrderItems(order: Order, cart: Cart): List<OrderItem> {
        return cart.items.map { cartItem ->

            val product = cartItem.product

            if (product != null) {
                product.quantity -= cartItem.quantity
                productRepository.save(product)
            }

            OrderItem(
                quantity = cartItem.quantity,
                price = cartItem.totalPrice,
                order = order,
                product = cartItem.product!!
            )
        }
    }


    private fun calculateTotalAmount(orderItemList: List<OrderItem>): BigDecimal {
        return orderItemList.stream().map { orderItem ->
            orderItem.product.price!!.multiply(BigDecimal(orderItem.quantity))
        }.reduce(BigDecimal.ZERO, BigDecimal::add)
    }

    fun validateOrder(orderItems: List<OrderItem>): Boolean {
        if (orderItems.size > customConfig.maxOrderItems) {
            throw IllegalArgumentException("Maximum allowed items exceeded!")
        }
        return true
    }

    fun checkMinAmount(finalTotalAmount: BigDecimal): Boolean {
        if (finalTotalAmount < customConfig.minAmount) {
            throw IllegalArgumentException("Minimum allowed items exceeded!")
        }
        return true
    }

    override fun getOrder(orderId: Long): Order {
        return orderRepository.findById(orderId)
            .orElseThrow { OrderNotFoundException("Order not found for id $orderId") }
    }

    override fun getUserOrders(userId: Long): MutableList<Order> {
        return orderRepository.findByUserId(userId)
    }
}