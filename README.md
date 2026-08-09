# Promoções Marins

MVP modular que descobre ofertas, avalia desconto, evita republicações e entrega mensagens por um canal substituível.

## Executar

Requer Java 21 e Maven 3.9+. Copie `.env.example` para `.env`, inicie o banco com `docker compose up -d` e execute `mvn spring-boot:run`.

O provider mock vem habilitado para desenvolvimento. A saúde fica em `GET /actuator/health`.

## WhatsApp

Defina `WHATSAPP_ENABLED=true`, `WHATSAPP_BASE_URL`, `WHATSAPP_API_KEY` e `WHATSAPP_GROUP_ID`. O adapter WAHA usa `POST /api/sendText` com `chatId` e `text`.
