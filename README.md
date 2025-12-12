# PetFriends - Microsserviços

Dois microsserviços Spring Boot comunicando via RabbitMQ.

- **petfriends-almoxarifado** (porta 8081)
- **petfriends-transporte** (porta 8082)

## Executar

```bash
docker-compose up -d
cd petfriends-almoxarifado && mvn spring-boot:run
cd petfriends-transporte && mvn spring-boot:run
```

---

## Exercícios

### 1. DDD - Entities, Repositories e Value Objects

**Almoxarifado:**
- `domain/model/Estoque.java`
- `domain/model/value_object/QuantidadeProduto.java`
- `domain/repository/EstoqueRepository.java`

**Transporte:**
- `domain/model/Remessa.java`
- `domain/model/value_object/Endereco.java`
- `domain/repository/RemessaRepository.java`

### 2. Domain Events

**2.1** A consulta de disponibilidade de produtos é afetada, pois depende do estoque atualizado via eventos.

**2.2** Enviar só o ID exige que o consumidor busque os dados (acoplamento). Payload completo já entrega tudo pronto (desacoplado).

**2.3/2.4** DTOs dos eventos:
- `infrastructure/messaging/dto/PedidoEventDTO.java`

### 3. Event-Driven

**Configuração RabbitMQ:**
- `infrastructure/config/RabbitMQConfig.java`

**Listeners:**
- `infrastructure/messaging/listener/PedidoEventListener.java`
