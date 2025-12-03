# Projeto Mod04 - Sistema de Notificações com Kafka

Sistema distribuído de mensageria utilizando Apache Kafka com dois consumidores e um produtor para processamento de notificações.

## Tecnologias Utilizadas

- Java 21
- Spring Boot 3.5.7
- Spring Kafka
- Apache Kafka 7.5.0
- Apache Zookeeper
- Docker & Docker Compose
- Maven


## Infraestrutura Kafka

O ambiente utiliza um cluster Kafka com:
- 1 instância Zookeeper
- 3 brokers Kafka (kafka1, kafka2, kafka3)
- Portas: 9091, 9092, 9093

## Mensagens Kafka

### Entidade Notificacao

As mensagens trafegadas seguem a estrutura:

```java
public record Notificacao(
    String destinatario,
    String titulo,
    String mensagem,
    String tipo
)
```

### Tópico

- **notificacao-topic**: tópico principal onde as notificações são publicadas e consumidas

## Como Rodar o Projeto

### 1. Clonar o Repositório

```bash
git clone <url-do-repositorio>
cd modulo4
```

### 2. Subir a Infraestrutura Kafka e Consumidores

Execute o Docker Compose para iniciar Zookeeper, Kafka e os dois consumidores:

```bash
docker compose up --build
```

Este comando irá:
- Construir as imagens Docker dos consumidores
- Iniciar Zookeeper na porta 2181
- Iniciar 3 brokers Kafka (portas 9091, 9092, 9093)
- Iniciar mod04consumer01 na porta 8081
- Iniciar mod04consumer02 na porta 8082

### 3. Executar o Produtor

O produtor é executado fora do Docker Compose. Em um novo terminal, navegue até o diretório do produtor:

```bash
cd mod04.3_produtor
```

Compile e instale as dependências:

```bash
./mvnw clean install
```

Execute a aplicação:

```bash
./mvnw spring-boot:run
```

### 4. Verificar Funcionamento

Após iniciar o produtor, as notificações serão enviadas ao tópico Kafka e consumidas pelos dois consumidores. Verifique os logs dos containers para visualizar as mensagens processadas:

```bash
docker logs mod04consumer01 -f
docker logs mod04consumer02 -f
```
