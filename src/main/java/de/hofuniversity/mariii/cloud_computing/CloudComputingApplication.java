package de.hofuniversity.mariii.cloud_computing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("de.hofuniversity.mariii.cloud_computing.Repository")
public class CloudComputingApplication {

	public static void main(String[] args) {
		SpringApplication.run(CloudComputingApplication.class, args);
	}

}
