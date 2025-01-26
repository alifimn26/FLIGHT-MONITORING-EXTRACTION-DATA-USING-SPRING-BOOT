package my.uum.groupproject_thread_masters;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
        "my.uum.groupproject_thread_masters.controller",
        "my.uum.groupproject_thread_masters.service",
        "my.uum.groupproject_thread_masters.config"
}, excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = {
        ".*FlightDb1Application",
        ".*FlightDb3Application",
        ".*TemplateMyClassApplication"
}))
@EntityScan("my.uum.groupproject_thread_masters.model")
@EnableJpaRepositories(basePackages = "my.uum.groupproject_thread_masters.repository", entityManagerFactoryRef = "db2EntityManagerFactory", transactionManagerRef = "db2TransactionManager")
public class FlightDb2Application {
    public static void main(String[] args) {
        System.setProperty("server.port", "8081");
        SpringApplication.run(FlightDb2Application.class, args);
    }
}