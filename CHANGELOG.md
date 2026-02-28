# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2026-02-28

### Added
- Initial release of Isaac Treinos API
- User authentication with JWT tokens
- Student registration and role-based access control
- Class management (create, update, delete)
- Student enrollment in classes with maximum capacity (8 students)
- Subscription management (monthly, quarterly, annual)
- Real-time chat with WebSocket support
  - Class-wide messaging (broadcast to all students)
  - Private messaging between students and admin
- Promotion/news management
- Referral program for student acquisition
- Payment integration with Stripe
  - Payment intent creation
  - Payment confirmation and refunds
- Three AI agents ready for OpenAI integration
  - Architecture Agent
  - Functional Agent
  - Technical Agent
- Complete REST API with 40+ endpoints
- Swagger/OpenAPI documentation
- H2 in-memory database for development
- PostgreSQL support for production
- Comprehensive documentation
  - README with full feature list
  - Quick start guide
  - AI agents implementation guide
  - Contributing guidelines
  - Security policy

### Technical Details
- Built with Java 17 and Spring Boot 3.2.0
- Spring Security with JWT authentication
- JPA/Hibernate for ORM
- WebSocket with SockJS for real-time messaging
- Lombok for reducing boilerplate code
- Maven for build management

## Future Releases

### [1.1.0] - Planned
- [ ] Frontend application (React.js)
- [ ] Mobile app (Flutter)
- [ ] Complete OpenAI integration for AI agents
- [ ] Push notifications
- [ ] Student progress tracking

### [1.2.0] - Planned
- [ ] Analytics dashboard
- [ ] Advanced reporting
- [ ] Video integration for workouts
- [ ] Workout plan generation

## [Unreleased]

### In Development
- Frontend application
- Mobile application
- Enhanced AI features
- Notification system

---

## How to Keep Track

- **Security vulnerabilities**: See [SECURITY.md](.github/SECURITY.md)
- **Bug reports**: Open an issue with the "bug" label
- **Feature requests**: Open an issue with the "enhancement" label
- **Questions**: Use GitHub Discussions

## Version Support

| Version | Status | Release Date |
|---------|--------|--------------|
| 1.0.0 | Stable | 2026-02-28 |
| 0.x | Deprecated | N/A |
