package beu.edu.az.foodappmykotlin.auth.token

import beu.edu.az.foodappmykotlin.auth.entity.User
import jakarta.persistence.*

@Entity
data class Token(
    @Id
    @GeneratedValue
    var id: Int? = null,

    @Column(unique = true)
    var token: String,

    @Enumerated(EnumType.STRING)
    var tokenType: TokenType = TokenType.BEARER,

    var revoked: Boolean = false,

    var expired: Boolean = false,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User
)
