# CulturaHub

Sistema de gestão de eventos culturais (shows, peças de teatro, exposições e workshops) — back-end desenvolvido em **Java + Spring Boot**, seguindo uma arquitetura **REST API em camadas** (`controller` → `service` → `repository` → `model`).

Trabalho Final da disciplina de Modelagem e Arquitetura de Sistemas — UniSENAI.

## Tecnologias utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## Pré-requisitos

Antes de rodar o projeto, você precisa ter instalado:

1. **JDK 17** ou superior
2. **Maven 3.8+**
3. **PostgreSQL** (local ou em container Docker) já em execução

## Configuração do banco de dados

Crie um banco de dados no PostgreSQL para o projeto, por exemplo:

```sql
CREATE DATABASE culturahub;
```

No arquivo `src/main/resources/application.properties` (ou `application.yml`), configure a conexão de acordo com o seu ambiente:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/culturahub
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

> Ajuste `SEU_USUARIO`, `SUA_SENHA`, host e porta conforme a sua instalação local do PostgreSQL. Com `ddl-auto=update`, o Hibernate cria/atualiza automaticamente as tabelas (`tb_artista`, `tb_categoria`, `tb_evento`, `tb_ingresso`, `tb_local`) na primeira execução.

## Como compilar e executar o projeto localmente

1. **Clone ou extraia o projeto** e acesse a pasta raiz (onde está o `pom.xml`):
   ```bash
   cd Culturahub
   ```

2. **Compile o projeto com Maven:**
   ```bash
   mvn clean install
   ```

3. **Execute a aplicação:**
   ```bash
   mvn spring-boot:run
   ```
   Ou, alternativamente, execute o `.jar` gerado:
   ```bash
   java -jar target/culturahub-0.0.1-SNAPSHOT.jar
   ```

4. A aplicação sobe por padrão em:
   ```
   http://localhost:8080
   ```

## Endpoints principais da API

Todos os endpoints ficam sob o prefixo `/api/{recurso}` (ex.: `/api/artistas`, `/api/eventos`, `/api/locais`, `/api/ingressos`, `/api/categorias`), seguindo o padrão CRUD (create / listar / buscar por id / atualizar / deletar) e uma operação adicional de regra de negócio por entidade (ex.: `encerrarEvento`, `atualizarCache`, `bloquearLocal`, `encerrarVenda`, `alterarStatus`).

Recomenda-se testar os endpoints com **Postman**, **Insomnia** ou `curl`.

Exemplo de criação de um evento:

```bash
curl -X POST http://localhost:8080/api/eventos/criarEvento \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Show de Rock",
    "jsonDescricao": "Show de rock ao ar livre",
    "dataHora": "2026-08-15T20:00:00",
    "capacidade": 500,
    "preco": 120.00
  }'
```

## Estrutura de pacotes

```
com.trabalho.senai
├── controller/   → endpoints REST (@RestController)
├── service/      → regras de negócio
├── repository/   → acesso a dados (Spring Data JPA)
└── model/        → entidades JPA (@Entity)
```

## Observação
