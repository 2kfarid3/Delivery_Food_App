package beu.edu.az.foodappmykotlin.entity

import jakarta.persistence.*
import java.math.BigDecimal

@Entity
data class OrderItem(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    var quantity: Int = 1,

    var price: BigDecimal = BigDecimal.ZERO,

    @ManyToOne
    @JoinColumn(name = "order_id",  nullable = false)
    var order: Order,

    @ManyToOne
    @JoinColumn(name = "product_id",  nullable = false)
    var product: Product
)

