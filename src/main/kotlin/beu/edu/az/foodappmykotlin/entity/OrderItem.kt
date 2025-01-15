package beu.edu.az.foodappmykotlin.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*
import java.math.BigDecimal

@Entity
data class OrderItem(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    var quantity: Int = 1,

    var price: BigDecimal = BigDecimal.ZERO,

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "order_id",  nullable = false)
    var order: Order,

    @ManyToOne
    @JoinColumn(name = "product_id",  nullable = false)
    var product: Product
){
    override fun hashCode(): Int {
        return id.hashCode()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as OrderItem
        return id == other.id
    }

    override fun toString(): String {
        return "OrderItem(id=$id, productId=${product.id}, quantity=$quantity, price=$price)"
    }
}

