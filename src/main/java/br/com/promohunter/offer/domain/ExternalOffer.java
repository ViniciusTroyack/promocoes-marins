package br.com.promohunter.offer.domain;

import java.math.BigDecimal;
import java.net.URI;

public record ExternalOffer(String externalId, String title, BigDecimal originalPrice, BigDecimal currentPrice,
        URI productUrl, URI affiliateUrl, URI imageUrl) {
}
