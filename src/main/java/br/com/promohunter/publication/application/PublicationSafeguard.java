package br.com.promohunter.publication.application;

import br.com.promohunter.promotion.domain.PromotionStatus;
import br.com.promohunter.promotion.infrastructure.PromotionJpaRepository;
import br.com.promohunter.publication.infrastructure.PromoHunterProperties;
import org.springframework.stereotype.Component;
import java.time.*;

@Component
public class PublicationSafeguard {
  private final PromotionJpaRepository repository;
  private final PromoHunterProperties properties;

  public PublicationSafeguard(PromotionJpaRepository repository, PromoHunterProperties properties) {
    this.repository = repository;
    this.properties = properties;
  }

  public boolean allowsPublication() {
    Instant now = Instant.now();
    var limits = properties.publication();
    if (repository.countByStatusAndPublishedAtAfter(PromotionStatus.PUBLISHED, now.minus(Duration.ofHours(1))) >= limits
        .maximumPerHour())
      return false;
    return repository.findTopByStatusOrderByPublishedAtDesc(PromotionStatus.PUBLISHED)
        .map(p -> p.publishedAt().plus(limits.minimumInterval()).isBefore(now)).orElse(true);
  }
}
