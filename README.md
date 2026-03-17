<div align="center">

# ⚡ SnapLink

### Turn long URLs into powerful short links — instantly.

[![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)
[![PRs Welcome](https://img.shields.io/badge/PRs-Welcome-brightgreen?style=for-the-badge)](CONTRIBUTING.md)

</div>

---

## 🚀 Product Overview

**SnapLink** is a lightweight, production-ready URL shortener built on **Spring Boot**. It transforms unwieldy long URLs into clean, shareable short links — and redirects users back seamlessly.

Designed with a clean RESTful API, persistent storage, and a modular architecture, SnapLink is built to scale. Whether you're building a link-sharing feature into your product or running it as a standalone microservice, SnapLink gives you a rock-solid foundation.

> **Use case:** Shorten → Share → Redirect → Track. Simple, fast, extensible.

---

## ✨ Features

- 🔗 **Instant URL Shortening** — Convert any long URL into a compact short code
- ↩️ **Smart Redirects** — Short links resolve and redirect to original URLs with minimal latency
- 🔑 **Unique Code Generation** — Collision-resistant alphanumeric short codes generated per URL
- 🗄️ **Persistent Storage** — Full database persistence via Spring Data JPA (MySQL or H2)
- 🌐 **RESTful API** — Clean, well-structured endpoints ready for frontend or third-party integration
- ⚙️ **Configurable Backend** — Swap databases, tweak TTL, and configure base URL via `application.properties`
- 🧩 **Modular Architecture** — Layered MVC structure for easy extensibility and testing

---

## 🏗️ Architecture & Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17+ |
| Framework | Spring Boot 3.x |
| Web Layer | Spring MVC (REST) |
| Persistence | Spring Data JPA + Hibernate |
| Database | MySQL 8.0 (prod) / H2 (dev) |
| Build Tool | Maven |
| Testing | JUnit 5, Mockito |

### 📂 Project Structure

```
url-shortener/
├── src/
│   ├── main/
│   │   ├── java/com/example/urlshortener/
│   │   │   ├── controller/        # REST controllers — handles HTTP requests
│   │   │   ├── service/           # Business logic — URL generation & lookup
│   │   │   ├── repository/        # JPA repositories — database access layer
│   │   │   ├── model/             # Entity classes — URL mapping model
│   │   │   └── UrlShortenerApplication.java
│   │   └── resources/
│   │       └── application.properties
├── src/test/                      # Unit & integration tests
├── pom.xml
└── README.md
```

---

## 📸 Screenshots

> 🚧 UI screenshots coming soon. API is fully functional and testable via Postman or curl.

| Action | Preview |
|---|---|
| Shorten URL (POST) | _Postman screenshot placeholder_ |
| Redirect (GET) | _Browser redirect placeholder_ |

---

## ⚙️ Installation & Setup

### Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8.0 (or use the built-in H2 for local dev)

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/snaplink.git
cd snaplink
```

### 2. Configure the Database

Edit `src/main/resources/application.properties`:

```properties
# MySQL (Production)
spring.datasource.url=jdbc:mysql://localhost:3306/snaplink_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

# App Config
app.base-url=http://localhost:8080
```

> 💡 **For local development**, switch to H2 by commenting out MySQL config and enabling the H2 profile. No setup required.

### 3. Build & Run

```bash
mvn clean install
mvn spring-boot:run
```

The server will start at `http://localhost:8080`.

---

## 🔗 API Endpoints

Base URL: `http://localhost:8080/api`

| Method | Endpoint | Description | Request Body |
|---|---|---|---|
| `POST` | `/shorten` | Generate a short URL | `{ "url": "https://your-long-url.com" }` |
| `GET` | `/{shortCode}` | Redirect to original URL | — |
| `GET` | `/info/{shortCode}` | Get metadata for a short URL | — |
| `DELETE` | `/{shortCode}` | Delete a short URL mapping | — |

### Example

**Request:**
```bash
curl -X POST http://localhost:8080/api/shorten \
  -H "Content-Type: application/json" \
  -d '{"url": "https://www.example.com/some/very/long/path?query=value"}'
```

**Response:**
```json
{
  "shortCode": "aB3xZ9",
  "shortUrl": "http://localhost:8080/aB3xZ9",
  "originalUrl": "https://www.example.com/some/very/long/path?query=value",
  "createdAt": "2024-01-15T10:30:00Z"
}
```

---

## 🧪 Testing

The project includes unit and integration tests covering the service and controller layers.

```bash
# Run all tests
mvn test

# Run with coverage report
mvn test jacoco:report
```

Test coverage targets:
- ✅ Service layer — URL generation logic
- ✅ Controller layer — API request/response validation
- ✅ Repository layer — Database operations

---

## 🚀 Deployment

### Docker (Recommended)

```dockerfile
# Build image
docker build -t snaplink .

# Run with environment variables
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/snaplink_db \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=secret \
  snaplink
```

### Docker Compose

```bash
docker-compose up --build
```

### Manual JAR Deployment

```bash
mvn clean package -DskipTests
java -jar target/snaplink-0.0.1-SNAPSHOT.jar
```

---

## 🛣️ Roadmap

- [x] Core URL shortening & redirect
- [x] Persistent storage with JPA
- [ ] 📊 Click analytics & tracking dashboard
- [ ] 🕒 URL expiry / TTL support
- [ ] 🔐 User authentication & private links
- [ ] 📦 Rate limiting & abuse prevention
- [ ] 🌍 Custom domain support
- [ ] 🖥️ Frontend UI (React / Thymeleaf)
- [ ] 📈 Admin dashboard with link stats

---

## 🤝 Contributing

Contributions are welcome and appreciated! Here's how to get involved:

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/your-feature-name`
3. Commit your changes: `git commit -m 'feat: add your feature'`
4. Push to the branch: `git push origin feature/your-feature-name`
5. Open a Pull Request

Please follow [Conventional Commits](https://www.conventionalcommits.org/) and ensure all tests pass before submitting.

---

## 📄 License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

---

<div align="center">

Built with ☕ and Spring Boot · Star ⭐ this repo if you found it useful!

</div>
