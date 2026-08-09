package br.com.promohunter.offer.domain;

import jakarta.persistence.*;
import java.math.*;
import java.net.URI;
import java.time.Instant;
import java.util.*;

@Entity
@Table(name = "offers", uniqueConstraints = @UniqueConstraint(name = "uk_offer_provider_external", columnNames = {
    "provider", "external_id" }))
public class Offer {
  @Id
  private UUID id;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 40)
  private AffiliateProviderType provider;
  @Column(name = "external_id", nullable = false)
  private String externalId;
  @Column(nullable = false, length = 500)
  private String title;
  @Column(name = "original_price", nullable = false, precision = 19, scale = 2)
  private BigDecimal originalPrice;
  @Column(name = "current_price", nullable = false, precision = 19, scale = 2)
  private BigDecimal currentPrice;
  @Column(name = "product_url", nullable = false, length = 2048)
  private String productUrl;
  @Column(name = "affiliate_url", nullable = false, length = 2048)
  private String affiliateUrl;
  @Column(name = "image_url", length = 2048)
  private String imageUrl;
  @Column(name = "discovered_at", nullable = false)
  private Instant discoveredAt;

  protected Offer() {
  }

  private Offer(AffiliateProviderType provider, ExternalOffer source) {
    if (provider == null)
      throw new IllegalArgumentException("provider is required");
    if (source.externalId() == null || source.externalId().isBlank())
      throw new IllegalArgumentException("externalId is required");
    if (source.title() == null || source.title().isBlank())
      throw new IllegalArgumentException("title is required");
    if (source.currentPrice() == null || source.currentPrice().signum() <= 0)
      throw new IllegalArgumentException("currentPrice must be positive");
    if (source.originalPrice() == null || source.originalPrice().compareTo(source.currentPrice()) < 0)
      throw new IllegalArgumentException("originalPrice must be at least currentPrice");
    if (source.productUrl() == null || source.affiliateUrl() == null)
      throw new IllegalArgumentException("URLs are required");
    id = UUID.randomUUID();
    this.provider = provider;
    externalId = source.externalId();
    title = source.title().trim();
    originalPrice = source.originalPrice().setScale(2, RoundingMode.HALF_UP);
    currentPrice = source.currentPrice().setScale(2, RoundingMode.HALF_UP);
    productUrl = source.productUrl().toString();
    affiliateUrl = source.affiliateUrl().toString();
    imageUrl = source.imageUrl() == null ? null : source.imageUrl().toString();
    discoveredAt = Instant.now();
  }

  public static Offer from(AffiliateProviderType provider, ExternalOffer source) {
    return new Offer(provider, source);
  }

  public BigDecimal discountPercentage() {
    return originalPrice.subtract(currentPrice).multiply(BigDecimal.valueOf(100)).divide(originalPrice, 2,
        RoundingMode.HALF_UP);
  }

  public UUID id() {
    return id;
  }

  public AffiliateProviderType provider() {
    return provider;
  }

  public String externalId() {
    return externalId;
  }

  public String title() {
    return title;
  }

  public BigDecimal originalPrice() {
    return originalPrice;
  }

  public BigDecimal currentPrice() {
    return currentPrice;
  }

  public URI affiliateUrl() {
    return URI.create(affiliateUrl);
  }
}
