package beu.edu.az.foodappmykotlin.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore
import java.math.BigDecimal

@Entity
data class CartItem(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var quantity: Int = 0,
    var unitPrice: BigDecimal = BigDecimal.ZERO,
    var totalPrice: BigDecimal = BigDecimal.ZERO,

    @ManyToOne
    @JoinColumn(name = "product_id")
    var product: Product? = null,

    @JsonIgnore
    @ManyToOne(cascade = [CascadeType.ALL])
    @JoinColumn(name = "cart_id")
    var cart: Cart? = null
) {
    fun setTotalPrice() {
        this.totalPrice = this.unitPrice.multiply(BigDecimal(quantity))
    }
}

