# FAQ Assistant Backend

A Java Spring Boot backend service for managing FAQs, categories, tags, users, and AI‑generated draft answers using Groq free-tier LLMs.

---

## 🚀 Features

### Core
- CRUD for **FAQ**, **Category**, **Tag**, **User**
- Search FAQs by keywords
- Filter by category + tags
- Pagination support
- Many-to-many FAQ–Tags relationship
- AI endpoint `/faqs/suggest-answer` using **Groq LLaMA 3**

### Technical
- Spring Boot 3.5.x  
- PostgreSQL (via Docker)  
- JPA / Hibernate  
- schema.sql + data.sql auto-load  
- Testcontainers (no H2)  
- Global exception handling  
- DTO → Entity layered architecture  

---

## 🧱 Project Structure

```
src/main/java/com/faq_assistant/
  controller/
  service/
  repository/
  entity/
  dto/
  exception/
  FaqAssistantApplication.java
src/main/resources/
  schema.sql
  data.sql
  application.properties
```

---

## 🐳 Run PostgreSQL with Docker

```bash
docker run --name faq-postgres   -e POSTGRES_PASSWORD=postgres   -e POSTGRES_USER=postgres   -e POSTGRES_DB=faqdb   -p 5432:5432   -d postgres:16
```

Check DB:

```bash
docker exec -it faq-postgres psql -U postgres -d faqdb
```

---

## ⚙️ Spring Boot Configuration

`src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/faqdb
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.sql.init.mode=always
spring.jpa.hibernate.ddl-auto=none

groq.api.key=YOUR_KEY_HERE
```

---

## ▶️ Run Application

```bash
./gradlew clean bootRun
```

---

## 🧪 Test Endpoints

### Users
```
GET /users
GET /users/1
POST /users
```

### Categories
```
GET /categories
POST /categories
```

### Tags
```
GET /tags
POST /tags
```

### FAQs
```
GET /faqs
GET /faqs/1
POST /faqs
PUT /faqs/1
DELETE /faqs/1
```

### Search + Filtering
```
GET /faqs?search=password
GET /faqs?categoryId=1
GET /faqs?tags=1,2
GET /faqs?page=0&size=10
```

### AI Suggestion
```
POST /faqs/suggest-answer
{
  "question": "How can I reset my password?"
}
```

---

## 🧪 Tests

- Testcontainers PostgreSQL  
- MockMvc  
- Mockito for AI mocking  

Run:

```bash
./gradlew test
```

---