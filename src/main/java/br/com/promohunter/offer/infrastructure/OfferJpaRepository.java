package br.com.promohunter.offer.infrastructure;

import br.com.promohunter.offer.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface OfferJpaRepository extends JpaRepository<Offer, UUID> {
    boolean existsByProviderAndExternalId(AffiliateProviderType provider, String externalId);
}
