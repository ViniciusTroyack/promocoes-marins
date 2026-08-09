package br.com.promohunter.promotion.infrastructure;

import br.com.promohunter.promotion.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.Instant;
import java.util.*;

public interface PromotionJpaRepository extends JpaRepository<Promotion, UUID> {
    boolean existsByOffer_Id(UUID offerId);

    long countByStatusAndPublishedAtAfter(PromotionStatus status, Instant after);

    Optional<Promotion> findTopByStatusOrderByPublishedAtDesc(PromotionStatus status);
}
