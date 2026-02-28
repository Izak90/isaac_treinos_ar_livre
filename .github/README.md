# Isaac Treinos - Personal Training Academy Management API

> A robust, scalable Java Spring Boot API for managing personal training academies with AI-powered agents, real-time chat, and integrated payment processing.

## 🎯 Overview

**Isaac Treinos API** is a comprehensive solution for personal trainers to manage their training academies. Built with modern Java technologies and AI-ready architecture, it provides features for class management, student subscriptions, in-app messaging, and payment handling.

## ✨ Key Features

- **👥 Student Management** - Register and manage students with role-based access
- **📚 Class Management** - Create and organize classes (8 students max per class)
- **💰 Subscription System** - Monthly, quarterly, and annual subscription plans
- **💬 Real-Time Chat** - WebSocket-powered class conversations and private messaging
- **🤖 AI Agents** - Architecture, Functional, and Technical AI agents (OpenAI ready)
- **💳 Payment Integration** - Stripe payment processing for subscriptions
- **📢 Promotions** - Create and manage promotional offers
- **🔗 Referral Program** - Student referral system to grow the community
- **🔐 Enterprise Security** - JWT authentication, RBAC, BCrypt encryption

## 🚀 Quick Start

```bash
# Clone the repository
git clone https://github.com/yourusername/isaac-treinos-api.git
cd isaac_treinos_ar_livre

# Compile the project
mvn clean compile

# Run the application
mvn spring-boot:run
```

**API**: http://localhost:8080/api  
**Swagger UI**: http://localhost:8080/swagger-ui.html  
**Database Console**: http://localhost:8080/h2-console

## 📖 Documentation

- [README.md](../README.md) - Complete documentation
- [QUICKSTART.md](../QUICKSTART.md) - Quick start guide
- [AI_AGENTS_GUIDE.md](../AI_AGENTS_GUIDE.md) - AI agents implementation guide
- [API Endpoints](../README.md#api-endpoints) - RESTful API reference

## 🏗️ Architecture

```
Isaac Treinos API
├── REST Controllers (7)
├── Business Services (9)
├── Data Repositories (9)
├── Domain Models (9 Entities)
├── JWT Security
├── WebSocket Configuration
└── AI Agents Integration
```

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| **Framework** | Spring Boot 3.2.0 |
| **Language** | Java 17+ |
| **Security** | JWT, Spring Security, BCrypt |
| **Database** | JPA/Hibernate, H2 (dev), PostgreSQL (prod) |
| **Real-time** | WebSocket, SockJS |
| **Payments** | Stripe API |
| **AI** | OpenAI Integration Ready |
| **Docs** | Swagger/OpenAPI |
| **Build** | Maven 3.6+ |

## 🔐 Authentication

All API endpoints require JWT authentication (except `/auth/**`):

```bash
# 1. Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"password"}'

# 2. Use token in requests
curl http://localhost:8080/api/classes \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 📋 API Examples

### Create a Class (Admin Only)
```bash
POST /api/admin/classes
{
  "name": "Advanced Strength Training",
  "description": "Intense strength building program",
  "maxStudents": 8
}
```

### Create a Subscription
```bash
POST /api/subscriptions
{
  "classId": 1,
  "type": "MONTHLY",
  "monthlyFee": 50.00,
  "subscriptionStartDate": "2026-02-28T00:00:00",
  "subscriptionEndDate": "2026-03-28T23:59:59"
}
```

### Send Message to Class
```bash
POST /api/messages/class/1
{
  "senderId": 1,
  "content": "Great workout everyone!"
}
```

## 🤖 AI Agents

Three specialized AI agents ready for OpenAI integration:

- **ArchitectueAgent** - Analyzes system architecture and design patterns
- **FunctionalAgent** - Generates content and recommends features
- **TechnicalAgent** - Suggests optimizations and performance improvements

See [AI_AGENTS_GUIDE.md](../AI_AGENTS_GUIDE.md) for implementation details.

## 🗂️ Project Structure

```
src/
├── main/java/com/isaactreinos/api/
│   ├── controller/       # REST endpoints (7)
│   ├── service/          # Business logic (9)
│   ├── repository/       # Data access (9)
│   ├── model/            # Entities (9)
│   ├── dto/              # Data transfer objects (9)
│   ├── security/         # JWT & authentication (5)
│   ├── config/           # Spring configuration
│   ├── websocket/        # Real-time messaging
│   └── ai/               # AI agents (3)
└── resources/
    ├── application.yml   # Configuration
    └── data.sql          # Sample data
```

## 🧪 Testing

### Development Credentials
- **Email**: isaac@treinos.com
- **Password**: password

### Sample Data
The project includes sample data with:
- 1 Admin account
- 4 Student accounts
- 4 Classes with schedules
- Subscriptions and payments

## 📦 Dependencies

Key dependencies:
- `spring-boot-starter-web` - REST API
- `spring-boot-starter-security` - Authentication
- `spring-boot-starter-data-jpa` - Database
- `spring-boot-starter-websocket` - Real-time messaging
- `jjwt` - JWT implementation
- `stripe-java` - Payment processing
- `lombok` - Code generation

See [pom.xml](../pom.xml) for complete list.

## 🌐 Deployment

### Environment Variables
```env
JWT_SECRET=your_secret_key
STRIPE_API_KEY=your_stripe_key
OPENAI_API_KEY=your_openai_key
```

### Production Database
Connect to PostgreSQL by updating `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/isaac_treinos
    username: postgres
    password: your_password
```

## 🛣️ Roadmap

- [ ] Frontend (React/Vue)
- [ ] Mobile App (Flutter)
- [ ] Complete AI Agent Integration
- [ ] Notification System
- [ ] Analytics Dashboard
- [ ] Student Progress Tracking
- [ ] Video Integration
- [ ] Advanced Reporting

## 🤝 Contributing

We welcome contributions! Please see [CONTRIBUTING.md](.github/CONTRIBUTING.md) for guidelines.

## 📄 License

This project is licensed under the MIT License - see [LICENSE](../LICENSE) file for details.

## 💬 Support

- 📧 Email: isaac@treinos.com
- 🐛 Issues: [GitHub Issues](../../issues)
- 📚 Documentation: Check README.md

## 👤 Author

**Isaac** - Personal Trainer & Developer

---

<div align="center">

**[⬆ back to top](#isaac-treinos---personal-training-academy-management-api)**

Made with ❤️ for fitness professionals

</div>
