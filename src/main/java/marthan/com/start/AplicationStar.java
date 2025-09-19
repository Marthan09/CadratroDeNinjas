package marthan.com.start;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@EnableAutoConfiguration
@ComponentScan("marthan.com")
public class AplicationStar {
    public static void main(String[] args) {
        SpringApplication.run(AplicationStar.class, args);
    }
}
