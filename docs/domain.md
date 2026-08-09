# Domínio

`Offer` é uma oportunidade externa identificada unicamente por `(provider, externalId)`. Seu desconto é sempre calculado a partir dos preços.

`Promotion` é a decisão sobre uma oferta. Estados possíveis: `DISCOVERED`, `APPROVED`, `QUEUED`, `PUBLISHED`, `REJECTED`. Apenas promoções aprovadas podem ser publicadas.
