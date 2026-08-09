package br.com.promohunter.offer.application;

import br.com.promohunter.offer.domain.Offer;
import br.com.promohunter.offer.infrastructure.OfferJpaRepository;
import br.com.promohunter.offer.port.AffiliateProvider;
import br.com.promohunter.promotion.application.PromotionPipeline;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class OfferDiscoveryService {
    private final List<AffiliateProvider> providers;
    private final OfferJpaRepository offers;
    private final PromotionPipeline pipeline;

    public OfferDiscoveryService(List<AffiliateProvider> providers, OfferJpaRepository offers,
            PromotionPipeline pipeline) {
        this.providers = providers;
        this.offers = offers;
        this.pipeline = pipeline;
    }

    @Transactional
    public int discover() {
        int discovered = 0;
        for (var provider : providers)
            for (var source : provider.findOffers()) {
                if (offers.existsByProviderAndExternalId(provider.type(), source.externalId()))
                    continue;
                Offer offer = offers.save(Offer.from(provider.type(), source));
                pipeline.evaluateAndPublish(offer);
                discovered++;
            }
        return discovered;
    }
}
