package my.uum.groupproject_thread_masters;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableScheduling
@EnableBatchProcessing
@ComponentScan(basePackages = {
        "my.uum.groupproject_thread_masters.controller",
        "my.uum.groupproject_thread_masters.service",
        "my.uum.groupproject_thread_masters.config"
})
@EntityScan("my.uum.groupproject_thread_masters.model")
@EnableJpaRepositories(basePackages = "my.uum.groupproject_thread_masters.repository", entityManagerFactoryRef = "db1EntityManagerFactory", transactionManagerRef = "db1TransactionManager")
public class TemplateMyClassApplication {
    public static void main(String[] args) {
        SpringApplication.run(TemplateMyClassApplication.class, args);
    }
}
