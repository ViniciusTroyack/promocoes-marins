# Architecture Decisions

- ADR-001: monólito modular.
- ADR-002: Java 21 + Spring Boot 3; PostgreSQL + Flyway.
- ADR-003: integrações são ports and adapters; sistemas externos são substituíveis.
- ADR-004: processamento síncrono disparado por Spring Scheduler no MVP.
- ADR-005: toda oferta é deduplicada antes da promoção e toda publicação passa por safeguards.
- ADR-006: adapters têm timeout e falhas explícitas; secrets vêm somente do ambiente.
