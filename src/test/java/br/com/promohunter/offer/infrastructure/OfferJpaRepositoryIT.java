package br.com.promohunter.offer.infrastructure;

import br.com.promohunter.offer.domain.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import java.math.BigDecimal;
import java.net.URI;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class OfferJpaRepositoryIT {
  @Container static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:16-alpine");
  @DynamicPropertySource static void databaseProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
    registry.add("spring.datasource.username", POSTGRES::getUsername);
    registry.add("spring.datasource.password", POSTGRES::getPassword);
  }
  @Autowired OfferJpaRepository repository;
  @Test void persistsAndFindsOfferByProviderAndExternalId() {
    var source = new ExternalOffer("ABC123", "Produto", new BigDecimal("100"), new BigDecimal("80"), URI.create("https://example.com/product"), URI.create("https://example.com/affiliate"), null);
    repository.saveAndFlush(Offer.from(AffiliateProviderType.SHOPEE, source));
    assertEquals(true, repository.existsByProviderAndExternalId(AffiliateProviderType.SHOPEE, "ABC123"));
  }
}
