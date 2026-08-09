package br.com.promohunter.publication.application;

import br.com.promohunter.promotion.domain.Promotion;
import br.com.promohunter.publication.domain.PromotionMessage;
import org.springframework.stereotype.Component;
import java.text.NumberFormat;
import java.util.Locale;

@Component
public class PromotionMessageRenderer {
  private static final Locale BRAZIL = Locale.of("pt", "BR");

  public PromotionMessage render(Promotion promotion) {
    var offer = promotion.offer();
    var money = NumberFormat.getCurrencyInstance(BRAZIL);
    return new PromotionMessage("🔥 OFERTA\n\n" + offer.title() + "\n\nDe: ~" + money.format(offer.originalPrice())
        + "~\nPor: *" + money.format(offer.currentPrice()) + "*\n\n💸 "
        + offer.discountPercentage().stripTrailingZeros().toPlainString() + "% OFF\n\n🛒 Comprar:\n"
        + offer.affiliateUrl() + "\n\n⚠️ Preço sujeito a alteração.");
  }
}
