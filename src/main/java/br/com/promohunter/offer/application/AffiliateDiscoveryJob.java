package br.com.promohunter.offer.application;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
@ConditionalOnProperty(prefix = "promocoes-marins.scheduler", name = "enabled", havingValue = "true")
public class AffiliateDiscoveryJob {
    private final OfferDiscoveryService discovery;
    private final AtomicBoolean running = new AtomicBoolean();

    public AffiliateDiscoveryJob(OfferDiscoveryService discovery) {
        this.discovery = discovery;
    }

    @Scheduled(fixedDelayString = "${promocoes-marins.scheduler.fixed-delay}")
    public void run() {
        if (!running.compareAndSet(false, true))
            return;
        try {
            discovery.discover();
        } finally {
            running.set(false);
        }
    }
}
