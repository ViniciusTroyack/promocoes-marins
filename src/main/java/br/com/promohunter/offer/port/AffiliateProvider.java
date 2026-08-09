package br.com.promohunter.offer.port;

import br.com.promohunter.offer.domain.*;
import java.util.List;

public interface AffiliateProvider {
    AffiliateProviderType type();

    List<ExternalOffer> findOffers();
}
