package br.com.promohunter.offer.domain;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.net.URI;
import static org.junit.jupiter.api.Assertions.*;
class OfferTest {
 private ExternalOffer external(String original, String current) { return new ExternalOffer("id", "Produto", new BigDecimal(original), new BigDecimal(current), URI.create("https://example.com/product"), URI.create("https://example.com/link"), null); }
 @Test void calculatesTwentyPercentDiscount() { assertEquals(0, Offer.from(AffiliateProviderType.MOCK, external("100", "80")).discountPercentage().compareTo(new BigDecimal("20.00"))); }
 @Test void calculatesZeroDiscount() { assertEquals(0, Offer.from(AffiliateProviderType.MOCK, external("100", "100")).discountPercentage().compareTo(BigDecimal.ZERO)); }
 @Test void rejectsNegativeCurrentPrice() { assertThrows(IllegalArgumentException.class, () -> Offer.from(AffiliateProviderType.MOCK, external("100", "-1"))); }
 @Test void rejectsEmptyTitle() { var input=new ExternalOffer("id", " ", new BigDecimal("100"), new BigDecimal("80"), URI.create("https://example.com/product"), URI.create("https://example.com/link"), null); assertThrows(IllegalArgumentException.class, () -> Offer.from(AffiliateProviderType.MOCK, input)); }
}
