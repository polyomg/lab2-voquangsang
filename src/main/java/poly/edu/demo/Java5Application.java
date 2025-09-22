package poly.edu.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "poly.edu")
public class Java5Application {

    public static void main(String[] args) {
        SpringApplication.run(Java5Application.class, args);
    }

}
