package br.com.promohunter.promotion.application;

import br.com.promohunter.offer.domain.Offer;
import br.com.promohunter.promotion.domain.*;
import br.com.promohunter.promotion.infrastructure.PromotionJpaRepository;
import br.com.promohunter.publication.application.*;
import br.com.promohunter.publication.port.PublicationChannel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PromotionPipeline {
  private final PromotionJpaRepository promotions;
  private final PromotionScorer scorer;
  private final PromotionMessageRenderer renderer;
  private final PublicationSafeguard safeguard;
  private final PublicationChannel channel;

  public PromotionPipeline(PromotionJpaRepository promotions, PromotionScorer scorer, PromotionMessageRenderer renderer,
      PublicationSafeguard safeguard, PublicationChannel channel) {
    this.promotions = promotions;
    this.scorer = scorer;
    this.renderer = renderer;
    this.safeguard = safeguard;
    this.channel = channel;
  }

  @Transactional
  public void evaluateAndPublish(Offer offer) {
    if (promotions.existsByOffer_Id(offer.id()))
      return;
    Promotion promotion = promotions.save(Promotion.evaluate(offer, scorer.score(offer)));
    if (promotion.status() != PromotionStatus.APPROVED)
      return;
    if (!safeguard.allowsPublication())
      return;
    promotion.queue(renderer.render(promotion).content());
    channel.publish(new br.com.promohunter.publication.domain.PromotionMessage(promotion.message()));
    promotion.published();
  }
}
