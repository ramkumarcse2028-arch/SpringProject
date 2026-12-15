package in.strikes;

import in.strikes.payment.CardPayment;
import in.strikes.payment.PaymentService;
import in.strikes.payment.UpiPayment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan()
public class AppConfig {
    @Bean
    public User createuser(){
        return new User("Ram" , 20);
    }
    @Bean
    public CardService createCardService(){
        return new CardService();
    }
    @Bean("cp")
    public PaymentService createCardPayment(){
        return new CardPayment();
    }
    @Bean
    @Qualifier("upi")
    public PaymentService createUpiPayment() {
        return new UpiPayment();
    }

    @Bean
    public OrderService createOrderService(@Qualifier("cp") PaymentService paymentService) {
        return new OrderService(paymentService);

    }
}
