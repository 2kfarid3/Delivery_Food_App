package beu.edu.az.foodappmykotlin.entity

import beu.edu.az.foodappmykotlin.auth.entity.User
import beu.edu.az.foodappmykotlin.enums.OrderStatus
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "orders")
data class Order(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val orderId: Long? = null,

    val orderDate: LocalDateTime,

    val totalAmount: BigDecimal = BigDecimal.ZERO,

    @Enumerated(EnumType.STRING)
    val orderStatus: OrderStatus,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
    val orderItems: MutableSet<OrderItem> = HashSet(),

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    val user: User
)

