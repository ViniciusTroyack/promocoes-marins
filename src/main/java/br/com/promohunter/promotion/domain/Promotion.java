package br.com.promohunter.promotion.domain;

import br.com.promohunter.offer.domain.Offer;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;

@Entity
@Table(name = "promotions")
public class Promotion {
    @Id
    private UUID id;
    @OneToOne(optional = false)
    @JoinColumn(name = "offer_id", nullable = false, unique = true)
    private Offer offer;
    @Column(nullable = false)
    private int score;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PromotionStatus status;
    @Column(columnDefinition = "TEXT")
    private String message;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
    @Column(name = "published_at")
    private Instant publishedAt;

    protected Promotion() {
    }

    private Promotion(Offer offer, int score) {
        id = UUID.randomUUID();
        this.offer = offer;
        this.score = score;
        status = score >= 40 ? PromotionStatus.APPROVED : PromotionStatus.REJECTED;
        createdAt = Instant.now();
    }

    public static Promotion evaluate(Offer offer, int score) {
        return new Promotion(offer, score);
    }

    public void queue(String renderedMessage) {
        if (status != PromotionStatus.APPROVED)
            throw new IllegalStateException("only approved promotions can be queued");
        message = renderedMessage;
        status = PromotionStatus.QUEUED;
    }

    public void published() {
        if (status != PromotionStatus.QUEUED)
            throw new IllegalStateException("only queued promotions can be published");
        status = PromotionStatus.PUBLISHED;
        publishedAt = Instant.now();
    }

    public UUID id() {
        return id;
    }

    public Offer offer() {
        return offer;
    }

    public int score() {
        return score;
    }

    public PromotionStatus status() {
        return status;
    }

    public String message() {
        return message;
    }

    public Instant publishedAt() {
        return publishedAt;
    }
}
