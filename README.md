# ⚡ DevPulse API - Telemetry Backend

**[English](#english) | [Português](#português)**

---

<a name="english"></a>

## 🚀 DevPulse API - Backend Telemetry

A high-performance reactive REST API built with **Quarkus** and **Java 17/21** for persistence and management of metrics in the DevPulse ecosystem.

---

## 🛠️ Technologies Used

* **Java 17/21**
* **Quarkus 3.x**
* **RESTEasy Reactive Jackson**
* **Hibernate ORM with Panache**
* **H2 Database** (In-memory for development)

---

## 🔌 REST Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/v1/services` | Lists all monitored services |
| `POST` | `/api/v1/services` | Registers a new microservice |
| `DELETE` | `/api/v1/services/{id}` | Removes a service by UUID |

---

## 🚀 How to Run

### Development Mode (Live Coding)

```bash
./mvnw quarkus:dev
```

The API will respond on `http://localhost:8080`

> **_NOTE:_** Quarkus includes a Dev UI available at `http://localhost:8080/q/dev/` in development mode.

### Building and Running the Application

Package the application:

```bash
./mvnw package
```

This produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.

Run the application:

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

### Building an Über-JAR

```bash
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

Run the über-jar:

```bash
java -jar target/*-runner.jar
```

### Creating a Native Executable

```bash
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, build in a container:

```bash
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

Execute the native binary:

```bash
./target/devpulse-api-1.0-SNAPSHOT-runner
```

---

## 📚 Related Guides

- [JDBC Driver - H2](https://quarkus.io/guides/datasource): Connect to the H2 database via JDBC
- [Hibernate ORM with Panache](https://quarkus.io/guides/hibernate-orm-panache): Simplified JPA/Hibernate data access layer with active record and repository patterns
- [Quarkus Documentation](https://quarkus.io/): Official Quarkus framework documentation

---

<a name="português"></a>

# ⚡ DevPulse API - Backend de Telemetria

API REST Reativa de alta performance construída com **Quarkus** e **Java 17/21** para persistência e gestão de métricas do ecossistema DevPulse.

---

## 🛠️ Tecnologias Utilizadas

* **Java 17/21**
* **Quarkus 3.x**
* **RESTEasy Reactive Jackson**
* **Hibernate ORM com Panache**
* **H2 Database** (Em memória para desenvolvimento)

---

## 🔌 Endpoints REST

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/api/v1/services` | Lista todos os serviços monitorados |
| `POST` | `/api/v1/services` | Registra um novo microsserviço |
| `DELETE` | `/api/v1/services/{id}` | Remove um serviço por UUID |

---

## 🚀 Como Executar

### Modo Desenvolvimento (Live Coding Ativo)

```bash
./mvnw quarkus:dev
```

A API responderá na porta `http://localhost:8080`

> **_NOTA:_** Quarkus inclui uma Dev UI disponível em `http://localhost:8080/q/dev/` no modo desenvolvimento.

### Empacotamento e Execução da Aplicação

Empacotar a aplicação:

```bash
./mvnw package
```

Produz o arquivo `quarkus-run.jar` no diretório `target/quarkus-app/`.

Executar a aplicação:

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

### Construindo um Über-JAR

```bash
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

Executar o über-jar:

```bash
java -jar target/*-runner.jar
```

### Criando um Executável Nativo

```bash
./mvnw package -Dnative
```

Ou, se você não tiver GraalVM instalado, construa em um container:

```bash
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

Execute o binário nativo:

```bash
./target/devpulse-api-1.0-SNAPSHOT-runner
```

---

## 📚 Guias Relacionados

- [JDBC Driver - H2](https://quarkus.io/guides/datasource): Conectar ao banco de dados H2 via JDBC
- [Hibernate ORM com Panache](https://quarkus.io/guides/hibernate-orm-panache): Camada de acesso a dados JPA/Hibernate simplificada com padrões active record e repository
- [Documentação Quarkus](https://quarkus.io/): Documentação oficial do framework Quarkus

