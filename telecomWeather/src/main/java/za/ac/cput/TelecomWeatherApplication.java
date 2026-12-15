package za.ac.cput;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching; // Add this import

@SpringBootApplication
@EnableCaching // Add this annotation
public class TelecomWeatherApplication {
	public static void main(String[] args) {
		SpringApplication.run(TelecomWeatherApplication.class, args);
	}
}