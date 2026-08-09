# Promoções Marins Agent Instructions

Leia `docs/product.md`, `docs/architecture.md` e `docs/domain.md` antes de alterar o projeto.

- Java 21, Spring Boot 3, PostgreSQL e Flyway.
- Não introduza microsserviços, Kafka, RabbitMQ, Redis ou segredos em código.
- Integrações externas ficam atrás de ports; domínio não conhece WAHA nem providers.
- Use injeção por construtor e mantenha regras de negócio fora de controllers e repositories.
- Toda regra deve possuir teste; persistência deve ser testada com PostgreSQL Testcontainers.
- Execute `mvn verify` antes de concluir.
