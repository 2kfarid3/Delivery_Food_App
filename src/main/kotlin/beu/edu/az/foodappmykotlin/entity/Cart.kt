package beu.edu.az.foodappmykotlin.entity

import java.math.BigDecimal
import jakarta.persistence.*

@Entity
data class Cart(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var totalAmount: BigDecimal = BigDecimal.ZERO,

    @OneToMany(mappedBy = "cart", cascade = [CascadeType.ALL], orphanRemoval = true)
    var items: MutableSet<CartItem> = HashSet()
)
