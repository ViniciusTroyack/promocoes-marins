package br.com.promohunter.publication.domain;

public record PromotionMessage(String content) {
    public PromotionMessage {
        if (content == null || content.isBlank())
            throw new IllegalArgumentException("content is required");
    }
}
