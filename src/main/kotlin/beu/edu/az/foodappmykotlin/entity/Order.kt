package beu.edu.az.foodappmykotlin.entity

import beu.edu.az.foodappmykotlin.auth.entity.User
import beu.edu.az.foodappmykotlin.enums.OrderStatus
import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "orders")
data class Order(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val orderId: Long? = null,

    var orderDate: LocalDateTime,

    var totalAmount: BigDecimal = BigDecimal.ZERO,

    @Enumerated(EnumType.STRING)
    var orderStatus: OrderStatus,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
    var orderItems: MutableList<OrderItem> = mutableListOf(),

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    var user: User? = null
){
    override fun hashCode(): Int {
        return orderId.hashCode()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as Order
        return orderId == other.orderId
    }

    override fun toString(): String {
        return "Order(orderId=$orderId, totalAmount=$totalAmount, orderStatus=$orderStatus, itemsCount=${orderItems.size})"
    }
}

