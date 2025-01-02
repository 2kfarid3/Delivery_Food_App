package beu.edu.az.foodappmykotlin.entity

import beu.edu.az.foodappmykotlin.auth.entity.User
import java.math.BigDecimal
import jakarta.persistence.*

@Entity
data class Cart(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var totalAmount: BigDecimal = BigDecimal.ZERO,

    @OneToMany(mappedBy = "cart", cascade = [CascadeType.ALL], orphanRemoval = true)
    var items: MutableSet<CartItem> = HashSet(),

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    var user: User
){
    fun addItem(item: CartItem) {
        items.add(item)
        item.cart = this
        updateTotalAmount()
    }

    fun removeItem(item: CartItem) {
        items.remove(item)
        item.cart = null
        updateTotalAmount()
    }

    fun updateTotalAmount() {
        totalAmount = items.sumOf { item ->
            item.unitPrice.multiply(BigDecimal.valueOf(item.quantity.toLong())) ?: BigDecimal.ZERO
        }
    }

    override fun hashCode(): Int {
        return id.hashCode()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as Cart
        return id == other.id
    }

    override fun toString(): String {
        return "Cart(id=$id, itemsCount=${items.size})"
    }
}
