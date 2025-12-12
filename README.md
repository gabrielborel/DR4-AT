# PetFriends - Microsserviços

Projeto com dois microsserviços Spring Boot que se comunicam via RabbitMQ e serviram como base para aplicar os exercícios do DR4-AT

## Microsserviços

- **petfriends-almoxarifado** (porta 8081) - Gerencia estoque
- **petfriends-transporte** (porta 8082) - Gerencia remessas

## Executando o projeto

Rodar o RabbitMQ com Docker Compose:

```bash
docker-compose up -d
```

Rodar os microsserviços:

```bash
cd petfriends-almoxarifado && mvn spring-boot:run
cd petfriends-transporte && mvn spring-boot:run
```

## Exercícios

### 1. Transformar monólitos em microsserviços (DDD)

#### 1.1 Entity e Repository do PetFriends_Almoxarifado

- Entity: [`petfriends-almoxarifado/.../domain/model/Estoque.java`](petfriends-almoxarifado/src/main/java/com/petfriends/almoxarifado/domain/model/Estoque.java)
- Repository: [`petfriends-almoxarifado/.../domain/repository/EstoqueRepository.java`](petfriends-almoxarifado/src/main/java/com/petfriends/almoxarifado/domain/repository/EstoqueRepository.java)

#### 1.2 Value Object do PetFriends_Almoxarifado

- [`petfriends-almoxarifado/.../domain/model/value_object/QuantidadeProduto.java`](petfriends-almoxarifado/src/main/java/com/petfriends/almoxarifado/domain/model/value_object/QuantidadeProduto.java)

#### 1.3 Entity e Repository do PetFriends_Transporte

- Entity: [`petfriends-transporte/.../domain/model/Remessa.java`](petfriends-transporte/src/main/java/com/petfriends/transporte/domain/model/Remessa.java)
- Repository: [`petfriends-transporte/.../domain/repository/RemessaRepository.java`](petfriends-transporte/src/main/java/com/petfriends/transporte/domain/repository/RemessaRepository.java)

#### 1.4 Value Object do PetFriends_Transporte

- [`petfriends-transporte/.../domain/model/value_object/Endereco.java`](petfriends-transporte/src/main/java/com/petfriends/transporte/domain/model/value_object/Endereco.java)

---

### 3. Microsserviços Event-Driven

#### 3.1 Configuração RabbitMQ do PetFriends_Almoxarifado

- [`petfriends-almoxarifado/.../infrastructure/config/RabbitMQConfig.java`](petfriends-almoxarifado/src/main/java/com/petfriends/almoxarifado/infrastructure/config/RabbitMQConfig.java)

#### 3.2 Listener de eventos do PetFriends_Almoxarifado

- [`petfriends-almoxarifado/.../messaging/listener/PedidoEventListener.java`](petfriends-almoxarifado/src/main/java/com/petfriends/almoxarifado/infrastructure/messaging/listener/PedidoEventListener.java)

#### 3.3 Configuração RabbitMQ do PetFriends_Transporte

- [`petfriends-transporte/.../infrastructure/config/RabbitMQConfig.java`](petfriends-transporte/src/main/java/com/petfriends/transporte/infrastructure/config/RabbitMQConfig.java)

#### 3.4 Listener de eventos do PetFriends_Transporte

- [`petfriends-transporte/.../messaging/listener/PedidoEventListener.java`](petfriends-transporte/src/main/java/com/petfriends/transporte/infrastructure/messaging/listener/PedidoEventListener.java)
