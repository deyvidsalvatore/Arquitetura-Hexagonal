# Arquitetura Hexagonal

A **Arquitetura Hexagonal** (ou Ports & Adapters) desacopla a lógica de negócio da aplicação de serviços externos, proporcionando **testabilidade, flexibilidade e manutenção simplificada**.

- **Ports**: interfaces que definem os pontos de entrada e saída da aplicação.
- **Adapters**: implementações dessas interfaces que integram a aplicação a sistemas externos.
- **Benefícios**: desacoplar a lógica de negócio das dependências externas facilita testes e manutenção sem precisar de terceiros.

---

## 1. Adapters
Responsáveis por adaptar o mundo externo para conversar com a aplicação.  
Aqui ficam implementações técnicas (Spring, REST, mensageria, banco, etc).

### 1.1 Adapters In
Adapters de **entrada** (quem chama a aplicação).

- **Controller**  
  Controllers REST (ex: Spring `@RestController`) recebem requisições HTTP, validam dados e chamam os ports de entrada.

- **Consumer**  
  Consumidores de mensagens (Kafka, RabbitMQ, etc) recebem eventos/mensagens externas e chamam os use cases.

### 1.2 Adapters Out
Adapters de **saída** (quem a aplicação chama).

- **Client**  
  Clientes HTTP / Feign / WebClient usados para chamar APIs externas.

- **Repository**  
  Implementações de persistência (JPA, JDBC, Mongo, etc), que implementam os ports de saída definidos no core.

---

## 2. Application Core
Onde fica o coração do sistema (**regra de negócio pura**).

### 2.1 Domain
Entidades de domínio e objetos de valor.  
Contêm regras de negócio e **não dependem de frameworks**.

### 2.2 UseCase
Casos de uso da aplicação.  
Orquestram o fluxo: recebem dados, aplicam regras e usam ports.

---

## 3. Application Ports
Definição dos contratos (**interfaces**) que conectam core e adapters.

- **Ports In**  
  Interfaces de entrada (UseCase interfaces) que dizem o que a aplicação pode fazer.  
  Chamadas por controllers e consumers.

- **Ports Out**  
  Interfaces de saída que dizem o que a aplicação precisa do mundo externo (ex: salvar no banco, chamar API).

---

## 4. Config
Configurações da aplicação (Spring Config, Beans, Mappers, etc).  
Classes que ligam adapters aos ports, mantendo o fluxo arquitetural correto.
