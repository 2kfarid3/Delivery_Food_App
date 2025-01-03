package beu.edu.az.foodappmykotlin.auth.controller

import beu.edu.az.foodappmykotlin.auth.dto.LoginRequest
import beu.edu.az.foodappmykotlin.auth.dto.RegisterRequest
import beu.edu.az.foodappmykotlin.auth.dto.UserResponse
import beu.edu.az.foodappmykotlin.auth.service.AuthenticationService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/login")
class AuthenticationController(
    private val authenticationService: AuthenticationService
) {

    @PostMapping("/save")
    fun save(@RequestBody registerRequest: RegisterRequest): ResponseEntity<UserResponse> {
        return ResponseEntity.ok(authenticationService.save(registerRequest))
    }

    @PostMapping("/auth")
    fun auth(@RequestBody loginRequest: LoginRequest): ResponseEntity<UserResponse> {
        return ResponseEntity.ok(authenticationService.auth(loginRequest))
    }
}
