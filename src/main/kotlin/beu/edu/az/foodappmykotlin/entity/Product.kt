package beu.edu.az.foodappmykotlin.entity

import jakarta.persistence.*
import java.math.BigDecimal

@Entity
data class Product(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var name: String? = null,

    var star: Double = 5.0,

    var price: BigDecimal? = null,

    var quantity: Int = 1,

    var description: String? = null,

    @ManyToOne(cascade = [CascadeType.ALL])
    @JoinColumn(name = "category_id")
    var category: Category
)