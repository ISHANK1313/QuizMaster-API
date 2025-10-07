# 🚀 Quiz API - RESTful Backend Service

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen?style=for-the-badge&logo=spring&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![JPA](https://img.shields.io/badge/Spring%20Data%20JPA-blue?style=for-the-badge&logo=spring&logoColor=white)
![H2](https://img.shields.io/badge/H2%20Database-embedded-yellow?style=for-the-badge)
![REST](https://img.shields.io/badge/REST%20API-ready-success?style=for-the-badge)

**A production-ready RESTful API for managing quiz categories and questions with full CRUD operations**

[Features](#-features) • [API Endpoints](#-api-endpoints) • [Quick Start](#-quick-start) • [Architecture](#-architecture) • [Examples](#-usage-examples)

</div>

---

## 🎯 What This API Does

A **complete backend solution** for quiz applications with:
- ✅ Dynamic category management
- ✅ Question bank with multiple-choice support
- ✅ RESTful endpoints for all operations
- ✅ Embedded H2 database (zero setup!)
- ✅ JPA relationships with eager loading
- ✅ Production-ready Spring Boot architecture

Perfect for **quiz apps, learning platforms, exam systems, and educational tools**.

---

## ✨ Features

### 🗂️ Category Management
- Create unlimited quiz categories (Java, Math, History, etc.)
- Fetch all available categories
- Automatic relationship mapping with questions

### 📝 Question Management
- Add questions with 4 multiple-choice options
- Specify correct answer index (0-3)
- Link questions to categories
- Retrieve questions by category name
- Get individual questions by ID

### 🏗️ Technical Excellence
- **Spring Boot 3.5.6** - Latest stable release
- **Spring Data JPA** - Simplified database operations
- **H2 In-Memory Database** - No external DB setup needed
- **RESTful Architecture** - Clean API design
- **One-to-Many Relationships** - Proper entity mapping
- **Maven Build System** - Industry-standard dependency management

---

## 📡 API Endpoints

### Category Endpoints

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `POST` | `/api/category` | Create new category | `{"category": "Java"}` |
| `GET` | `/api/quizzes` | Get all categories | - |

### Question Endpoints

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `POST` | `/api/problem` | Add new question | See example below |
| `GET` | `/api/problem` | Get all questions | - |
| `GET` | `/api/problem/{id}` | Get question by ID | - |
| `GET` | `/api/quiz/{name}` | Get all questions for a category | - |

---

## 🚀 Quick Start

### Prerequisites
- **Java 17** or higher
- **Maven** 3.6+ (or use included Maven wrapper)

### Option 1: Using Maven Wrapper (Recommended)

**On Windows:**
```bash
# Run the application
mvnw.cmd spring-boot:run
```

**On Linux/Mac:**
```bash
# Make script executable (first time only)
chmod +x mvnw

# Run the application
./mvnw spring-boot:run
```

### Option 2: Using Maven

```bash
# Build the project
mvn clean package

# Run the JAR
java -jar target/quiz-api-0.0.1-SNAPSHOT.jar
```

### Option 3: IDE (IntelliJ/Eclipse)

1. Import as Maven project
2. Run `QuizApiApplication.java`

---

**Server starts at:** `http://localhost:8080`

The H2 database runs in-memory - **no configuration needed!**

---

## 💻 Usage Examples

### 1️⃣ Create a Category

```bash
curl -X POST http://localhost:8080/api/category \
  -H "Content-Type: application/json" \
  -d '{"category": "Java Basics"}'
```

**Response:**
```json
{
  "id": 1,
  "category": "Java Basics"
}
```

---

### 2️⃣ Add a Question

```bash
curl -X POST http://localhost:8080/api/problem \
  -H "Content-Type: application/json" \
  -d '{
    "question": "What is the default value of boolean in Java?",
    "option1": "true",
    "option2": "false",
    "option3": "null",
    "option4": "0",
    "rightIndex": 1,
    "category": {"id": 1}
  }'
```

**Response:**
```json
{
  "id": 1,
  "question": "What is the default value of boolean in Java?",
  "option1": "true",
  "option2": "false",
  "option3": "null",
  "option4": "0",
  "rightIndex": 1
}
```

---

### 3️⃣ Get All Categories

```bash
curl http://localhost:8080/api/quizzes
```

**Response:**
```json
[
  {
    "id": 1,
    "category": "Java Basics"
  },
  {
    "id": 2,
    "category": "Mathematics"
  }
]
```

---

### 4️⃣ Get Questions by Category

```bash
curl http://localhost:8080/api/quiz/Java%20Basics
```

**Response:**
```json
[
  {
    "problem": "What is the default value of boolean in Java?",
    "options": ["true", "false", "null", "0"],
    "rightIndex": 1
  },
  {
    "problem": "Which keyword is used to inherit a class?",
    "options": ["inherits", "extends", "implements", "inherit"],
    "rightIndex": 1
  }
]
```

---

### 5️⃣ Get Single Question by ID

```bash
curl http://localhost:8080/api/problem/1
```

**Response:**
```json
{
  "id": 1,
  "question": "What is the default value of boolean in Java?",
  "option1": "true",
  "option2": "false",
  "option3": "null",
  "option4": "0",
  "rightIndex": 1,
  "category": {
    "id": 1,
    "category": "Java Basics"
  }
}
```

---

## 🏗️ Project Architecture

### 📁 Directory Structure

```
quiz-api/
├── src/main/java/com/quizapp/quiz_api/
│   ├── QuizApiApplication.java          # Main Spring Boot application
│   ├── Question.java                    # DTO for frontend response
│   ├── controller/
│   │   └── QuizController.java          # REST endpoints
│   ├── entity/
│   │   ├── Category.java                # Category entity (DB table)
│   │   └── ProblemTable.java            # Question entity (DB table)
│   ├── repository/
│   │   ├── CategoryRepo.java            # Category data access
│   │   └── ProblemRepo.java             # Question data access
│   └── service/
│       └── QuizService.java             # Business logic layer
├── src/main/resources/
│   └── application.properties           # Configuration
├── pom.xml                              # Maven dependencies
└── mvnw / mvnw.cmd                      # Maven wrapper scripts
```

---

### 🔧 Tech Stack Breakdown

#### **Core Framework**
- **Spring Boot 3.5.6** - Modern Java framework for building production-grade applications
- **Spring Web** - RESTful web services with embedded Tomcat server

#### **Database Layer**
- **Spring Data JPA** - Simplifies database operations with repository pattern
- **H2 Database** - Lightweight in-memory database (perfect for development/testing)

#### **Build System**
- **Maven** - Dependency management and build automation
- **Maven Wrapper** - Included for consistent builds across environments

---

## 🎨 Entity Relationships

```
┌──────────────┐         ┌──────────────────┐
│   Category   │         │   ProblemTable   │
├──────────────┤         ├──────────────────┤
│ id (PK)      │◄───────┤│ id (PK)          │
│ category     │  1:N   ││ question         │
└──────────────┘         ││ option1          │
                         ││ option2          │
                         ││ option3          │
                         ││ option4          │
                         ││ rightIndex       │
                         ││ category_id (FK) │
                         └──────────────────┘
```

**Relationship:** One Category → Many Questions

---

## 🔍 Key Features Explained

### 1. **Clean Architecture**
```
Controller → Service → Repository → Database
```
- **Controller**: Handles HTTP requests/responses
- **Service**: Contains business logic
- **Repository**: Database operations (auto-generated by JPA!)

### 2. **DTO Pattern**
The `Question.java` class is a **Data Transfer Object** that:
- Simplifies frontend responses
- Hides database implementation details
- Returns clean JSON without circular references

### 3. **JPA Relationships**
```java
@OneToMany(fetch = FetchType.EAGER, mappedBy = "category")
private List<ProblemTable> problems;
```
- Automatically loads questions when fetching categories
- Cascading operations for data integrity

### 4. **Custom Query Methods**
```java
List<ProblemTable> findByCategoryCategory(String categoryName);
```
- Spring Data JPA generates SQL automatically!
- No need to write queries manually

---

## 🧪 Testing the API

### Using cURL

```bash
# Test server is running
curl http://localhost:8080/api/quizzes

# Create category and capture ID
curl -X POST http://localhost:8080/api/category \
  -H "Content-Type: application/json" \
  -d '{"category": "Test Category"}' \
  | jq .id

# Add question to that category
curl -X POST http://localhost:8080/api/problem \
  -H "Content-Type: application/json" \
  -d '{
    "question": "Sample question?",
    "option1": "A", "option2": "B",
    "option3": "C", "option4": "D",
    "rightIndex": 0,
    "category": {"id": 1}
  }'
```

### Using Postman

1. Import endpoints as a collection
2. Set base URL: `http://localhost:8080`
3. Add `Content-Type: application/json` header
4. Test each endpoint with sample data

---

## ⚙️ Configuration

### Database Configuration

The API uses **H2 in-memory database** by default. To switch to persistent storage:

**Edit `application.properties`:**
```properties
# H2 Console (optional - for debugging)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Database URL (file-based persistence)
spring.datasource.url=jdbc:h2:file:./data/quizdb
spring.jpa.hibernate.ddl-auto=update
```

Access H2 Console: `http://localhost:8080/h2-console`

---

## 📊 Performance Tips

1. **Connection Pooling** - Already included in Spring Boot
2. **Caching** - Add `@Cacheable` for frequently accessed data
3. **Pagination** - Use `Pageable` for large result sets
4. **Lazy Loading** - Switch to `FetchType.LAZY` if needed

---

## 🛠️ Common Issues & Solutions

### Port Already in Use
```bash
# Change port in application.properties
server.port=8081
```

### Maven Build Fails
```bash
# Clean and rebuild
./mvnw clean install -U
```

### Database Locked
```bash
# Restart the application (H2 in-memory resets automatically)
```

---

## 🎯 Future Enhancements

- [ ] User authentication with JWT
- [ ] Quiz session management
- [ ] Score tracking and leaderboards
- [ ] Question difficulty levels
- [ ] Image support for questions
- [ ] Time limits per question
- [ ] Random question selection
- [ ] Category-based scoring

---

## 📚 Learning Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Guide](https://spring.io/guides/gs/accessing-data-jpa/)
- [REST API Best Practices](https://restfulapi.net/)
- [H2 Database Documentation](https://www.h2database.com/html/main.html)

---

## 🤝 Contributing

Contributions are welcome! Feel free to:
1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

---

## 📞 Support

For issues or questions:
- Open an issue in the repository
- Check existing documentation
- Review Spring Boot guides

---

<div align="center">

### ⭐ Star this repo if you found it helpful!

**Built with Spring Boot • Powered by Java**

</div>
