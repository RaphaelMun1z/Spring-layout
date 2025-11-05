package io.github.raphaelmun1z.projetoIC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class ProjetoIcApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjetoIcApplication.class, args);
    }

}
