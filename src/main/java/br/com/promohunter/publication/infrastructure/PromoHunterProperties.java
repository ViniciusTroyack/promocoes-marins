package br.com.promohunter.publication.infrastructure;

import org.springframework.boot.context.properties.ConfigurationProperties;
import java.time.Duration;

@ConfigurationProperties(prefix = "promocoes-marins")
public record PromoHunterProperties(Publication publication, Whatsapp whatsapp) {
  public record Publication(Duration minimumInterval, int maximumPerHour) {
  }

  public record Whatsapp(boolean enabled, String baseUrl, String apiKey, String groupId, Duration timeout) {
  }
}
