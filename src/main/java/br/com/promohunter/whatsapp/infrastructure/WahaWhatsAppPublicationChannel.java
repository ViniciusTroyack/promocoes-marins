package br.com.promohunter.whatsapp.infrastructure;

import br.com.promohunter.publication.domain.PromotionMessage;
import br.com.promohunter.publication.infrastructure.PromoHunterProperties;
import br.com.promohunter.publication.port.PublicationChannel;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.Map;

@Component
@ConditionalOnProperty(prefix = "promocoes-marins.whatsapp", name = "enabled", havingValue = "true")
public class WahaWhatsAppPublicationChannel implements PublicationChannel {
  private final RestClient client;
  private final PromoHunterProperties.Whatsapp properties;

  public WahaWhatsAppPublicationChannel(RestClient.Builder builder, PromoHunterProperties properties) {
    this.properties = properties.whatsapp();
    var factory = new org.springframework.http.client.SimpleClientHttpRequestFactory();
    factory.setConnectTimeout(this.properties.timeout());
    factory.setReadTimeout(this.properties.timeout());
    this.client = builder.baseUrl(this.properties.baseUrl()).requestFactory(factory).build();
  }

  public void publish(PromotionMessage message) {
    if (properties.apiKey().isBlank() || properties.groupId().isBlank())
      throw new IllegalStateException("WhatsApp API key and group id are required when enabled");
    try {
      client.post().uri("/api/sendText").contentType(MediaType.APPLICATION_JSON)
          .header("X-API-Key", properties.apiKey())
          .body(Map.of("chatId", properties.groupId(), "text", message.content())).retrieve().toBodilessEntity();
    } catch (RuntimeException ex) {
      throw new PublicationUnavailableException("WAHA publication failed", ex);
    }
  }
}
