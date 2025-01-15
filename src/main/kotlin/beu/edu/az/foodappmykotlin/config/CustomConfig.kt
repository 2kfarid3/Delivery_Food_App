package beu.edu.az.foodappmykotlin.config

import org.springframework.context.annotation.Configuration
import org.springframework.beans.factory.annotation.Value
import java.math.BigDecimal

@Configuration
class CustomConfig {
    @Value("\${app.order.max-items}")
    var maxOrderItems: Int = 20

    @Value("\${app.order.min-amount}")
    var minAmount: BigDecimal = BigDecimal(10)

    @Value("\${app.user.password-min-length}")
    var minLength: Int = 3
}
