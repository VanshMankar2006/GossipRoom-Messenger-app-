package in.Shivansh.WhatsApp;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class WhatsAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(WhatsAppApplication.class, args);
		log.info("WhatsApp is running....");
	}

}
