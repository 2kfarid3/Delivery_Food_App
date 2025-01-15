package beu.edu.az.foodappmykotlin.auth.service

import beu.edu.az.foodappmykotlin.auth.dto.LoginRequest
import beu.edu.az.foodappmykotlin.auth.dto.RegisterRequest
import beu.edu.az.foodappmykotlin.auth.dto.UserResponse
import beu.edu.az.foodappmykotlin.auth.entity.User
import beu.edu.az.foodappmykotlin.auth.enums.Role
import beu.edu.az.foodappmykotlin.auth.repository.UserRepository
import beu.edu.az.foodappmykotlin.auth.token.Token
import beu.edu.az.foodappmykotlin.auth.token.TokenRepository
import beu.edu.az.foodappmykotlin.auth.token.TokenType
import beu.edu.az.foodappmykotlin.config.CustomConfig
import beu.edu.az.foodappmykotlin.exception.AlreadyExistsException
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthenticationService(
    private val userRepository: UserRepository,
    private val jwtService: JwtService,
    private val authenticationManager: AuthenticationManager,
    private val passwordEncoder: PasswordEncoder,
    private val tokenRepository: TokenRepository,
    private val customConfig: CustomConfig
) {

    fun save(registerRequest: RegisterRequest): UserResponse {
        val optionalUser = userRepository.findByUsername(registerRequest.username)
        if (optionalUser.isPresent) {
            throw AlreadyExistsException("User already exists!")
        }

        checkMinPasswordLength(registerRequest.password)

        val user = User(
            nameSurname = registerRequest.nameSurname,
            username = registerRequest.username,
            password = passwordEncoder.encode(registerRequest.password),
            role = Role.USER
        )

        val savedUser = userRepository.save(user)
        val jwtToken = jwtService.generateToken(user)
        saveUserToken(savedUser, jwtToken)

        return UserResponse(
            token = jwtToken,
            success = true,
            statusCode = 200
        )
    }

    fun auth(loginRequest: LoginRequest): UserResponse {

        checkMinPasswordLength(loginRequest.password)

        authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(
                loginRequest.username,
                loginRequest.password
            )
        )

        val user = userRepository.findByUsername(loginRequest.username).orElseThrow()
        val token = jwtService.generateToken(user)
        revokeUserAllTokens(user)
        saveUserToken(user, token)

        return UserResponse(
            token = token,
            success = true,
            statusCode = 200
        )
    }

    private fun saveUserToken(user: User, jwtToken: String) {
        val token = Token(
            user = user,
            token = jwtToken,
            tokenType = TokenType.BEARER,
            expired = false,
            revoked = false
        )
        tokenRepository.save(token)
    }

    private fun revokeUserAllTokens(user: User) {
        val validUserTokens = tokenRepository.findAllValidTokenByUserId(user.id!!.toInt())
        if (validUserTokens.isEmpty()) return

        validUserTokens.forEach {
            it.expired = true
            it.revoked = true
        }
        tokenRepository.saveAll(validUserTokens)
    }

    private fun checkMinPasswordLength(password: String): Boolean {
        if (password.length < customConfig.minLength) {
            throw IllegalStateException("Minimum length is ${customConfig.minLength}")
        }
        return true
    }
}
