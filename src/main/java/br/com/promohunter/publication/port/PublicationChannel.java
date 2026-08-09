package br.com.promohunter.publication.port;

import br.com.promohunter.publication.domain.PromotionMessage;

public interface PublicationChannel {
    void publish(PromotionMessage message);
}
