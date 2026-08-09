package br.com.promohunter.affiliate.infrastructure;
import br.com.promohunter.offer.domain.*;
import br.com.promohunter.offer.port.AffiliateProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.net.URI;
import java.util.List;
@Component @ConditionalOnProperty(prefix = "promocoes-marins.mock-provider", name = "enabled", havingValue = "true", matchIfMissing = true)
public class MockAffiliateProvider implements AffiliateProvider {
  public AffiliateProviderType type() { return AffiliateProviderType.MOCK; }
  public List<ExternalOffer> findOffers() { return List.of(new ExternalOffer("TEST-001", "PlayStation 5", new BigDecimal("3999.90"), new BigDecimal("2999.90"), URI.create("https://example.com/products/ps5"), URI.create("https://example.com/a/ps5"), null)); }
}
