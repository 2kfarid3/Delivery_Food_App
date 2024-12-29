package beu.edu.az.foodappmykotlin.entity

import jakarta.persistence.*

import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
data class Category(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var name: String? = null,

    @JsonIgnore
    @OneToMany(mappedBy = "category")
    var products: MutableList<Product> = mutableListOf()
) {

}
