# Finwise Auth Service (Spring Boot + JWT)

Java/Spring Boot ile geliştirilmiş, PostgreSQL kullanan, JWT tabanlı kimlik doğrulama servisi.
Register/Login akışı, JWT üretimi ve JWT doğrulama filter’ı içerir. Ayrıca standart JSON hata formatı (Global Exception Handling) mevcuttur.

## Tech Stack
- Java 21
- Spring Boot 3
- Spring Security (Stateless)
- JWT (jjwt)
- PostgreSQL (Docker)
- Spring Data JPA / Hibernate
- Lombok
- Gradle

## How to Run

### 1) Start PostgreSQL (Docker)
Project root’ta:

```bash
docker compose up -d
docker ps
