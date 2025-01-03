package beu.edu.az.foodappmykotlin.auth.controller

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/dashboard")
class DashboardController {

    @GetMapping
    fun helloWorld(): ResponseEntity<String> {
        return ResponseEntity("Hello World", HttpStatus.OK)
    }
}