package br.com.promohunter.promotion.application;

import br.com.promohunter.offer.domain.Offer;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class PromotionScorer {
    public int score(Offer offer) {
        BigDecimal d = offer.discountPercentage();
        if (d.compareTo(BigDecimal.valueOf(50)) >= 0)
            return 100;
        if (d.compareTo(BigDecimal.valueOf(40)) >= 0)
            return 80;
        if (d.compareTo(BigDecimal.valueOf(30)) >= 0)
            return 60;
        if (d.compareTo(BigDecimal.valueOf(20)) >= 0)
            return 40;
        if (d.compareTo(BigDecimal.TEN) >= 0)
            return 20;
        return 0;
    }
}
