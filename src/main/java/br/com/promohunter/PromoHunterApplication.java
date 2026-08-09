package br.com.promohunter;

import br.com.promohunter.publication.infrastructure.PromoHunterProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties(PromoHunterProperties.class)
public class PromoHunterApplication {
  public static void main(String[] args) {
    SpringApplication.run(PromoHunterApplication.class, args);
  }
}
