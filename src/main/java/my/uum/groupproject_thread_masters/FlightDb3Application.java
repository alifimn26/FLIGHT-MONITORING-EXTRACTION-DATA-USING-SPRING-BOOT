package my.uum.groupproject_thread_masters;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "my.uum.groupproject_thread_masters.controller",
        "my.uum.groupproject_thread_masters.service",
        "my.uum.groupproject_thread_masters.config"
})
@EntityScan("my.uum.groupproject_thread_masters.model")
public class FlightDb3Application {
    public static void main(String[] args) {
        SpringApplication.run(FlightDb3Application.class, args);
    }
}