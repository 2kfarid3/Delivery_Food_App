package beu.edu.az.foodappmykotlin.auth.service

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Service
import java.security.Key
import java.util.*


@Service
class JwtService {

    @Value("\${security.jwt.secret}")
    private lateinit var secretKey: String

    fun findUsername(jwtToken: String): String {
        return exportToken(jwtToken) { it.subject } // Subject bolumunden gotur
    }

    private fun <T> exportToken(jwtToken: String, claimsResolver: (Claims) -> T): T {
        // Tokeni parse edirik
        val claims = Jwts.parserBuilder()
            .setSigningKey(getKey())
            .build()
            .parseClaimsJws(jwtToken)
            .body

        return claimsResolver(claims)
    }

    private fun getKey(): Key {
        val keyBytes = Decoders.BASE64.decode(secretKey)
        return Keys.hmacShaKeyFor(keyBytes)
    }

    fun tokenControl(jwtToken: String, userDetails: UserDetails): Boolean {
        val username = findUsername(jwtToken)
        return (username == userDetails.username && !exportToken(jwtToken) { it.expiration }.before(Date()))
    }

    fun generateToken(user: UserDetails): String {
        val now = Date()
        val expirationTime = now.time + 864000000000L

        return Jwts.builder()
            .setClaims(HashMap<String, Any>())
            .setSubject(user.username)
            .setIssuedAt(Date(System.currentTimeMillis()))
            .setExpiration(Date(System.currentTimeMillis() + expirationTime))
            .signWith(getKey(), SignatureAlgorithm.HS256)
            .compact()
    }
}
