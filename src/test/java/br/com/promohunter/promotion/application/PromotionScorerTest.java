package br.com.promohunter.promotion.application;
import br.com.promohunter.offer.domain.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.net.URI;
import static org.junit.jupiter.api.Assertions.assertEquals;
class PromotionScorerTest {
 @Test void scoresDiscountBandsDeterministically() {
   var offer = Offer.from(AffiliateProviderType.MOCK, new ExternalOffer("1", "Item", new BigDecimal("100"), new BigDecimal("75"), URI.create("https://example.com/p"), URI.create("https://example.com/a"), null));
   assertEquals(40, new PromotionScorer().score(offer));
 }
}
