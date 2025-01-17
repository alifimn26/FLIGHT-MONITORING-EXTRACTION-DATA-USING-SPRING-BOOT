package my.uum.groupproject_thread_masters;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;

@SpringBootApplication
@EnableScheduling
@EnableBatchProcessing
public class TemplateMyClassApplication {

	public static void main(String[] args) {
		SpringApplication.run(TemplateMyClassApplication.class, args);
	}

}
