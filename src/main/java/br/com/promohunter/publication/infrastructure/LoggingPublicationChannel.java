package br.com.promohunter.publication.infrastructure;

import br.com.promohunter.publication.domain.PromotionMessage;
import br.com.promohunter.publication.port.PublicationChannel;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
@ConditionalOnProperty(prefix = "promocoes-marins.whatsapp", name = "enabled", havingValue = "false", matchIfMissing = true)
public class LoggingPublicationChannel implements PublicationChannel {
    private static final Logger log = LoggerFactory.getLogger(LoggingPublicationChannel.class);

    public void publish(PromotionMessage message) {
        log.info("PUBLICATION:\n{}", message.content());
    }
}
