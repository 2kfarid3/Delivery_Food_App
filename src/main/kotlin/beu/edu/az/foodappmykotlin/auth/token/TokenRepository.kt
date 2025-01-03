package beu.edu.az.foodappmykotlin.auth.token

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface TokenRepository : JpaRepository<Token, Int> {

    @Query(
        """
        select t from Token t inner join User u
        on t.user.id = u.id
        where u.id = :id and (t.expired = false or t.revoked = false)
        """
    )
    fun findAllValidTokenByUserId(id: Int): List<Token>

    fun findByToken(token: String): Optional<Token>
}
