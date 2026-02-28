# Contributing to Isaac Treinos API

First off, thank you for considering contributing to Isaac Treinos API! It's people like you that make this such a great tool.

## Code of Conduct

This project and everyone participating in it is governed by a Code of Conduct. By participating, you are expected to uphold this code.

## How Can I Contribute?

### Reporting Bugs

Before creating bug reports, please check the issue list as you might find out that you don't need to create one. When you are creating a bug report, please include as many details as possible:

* **Use a clear and descriptive title**
* **Describe the exact steps which reproduce the problem**
* **Provide specific examples to demonstrate the steps**
* **Describe the behavior you observed after following the steps**
* **Explain which behavior you expected to see instead and why**
* **Include screenshots and animated GIFs if possible**

### Suggesting Enhancements

Enhancement suggestions are tracked as GitHub issues. When creating an enhancement suggestion, please include:

* **Use a clear and descriptive title**
* **Provide a step-by-step description of the suggested enhancement**
* **Provide specific examples to demonstrate the steps**
* **Describe the current behavior and expected behavior**
* **Explain why this enhancement would be useful**

### Pull Requests

* Fill in the required template
* Follow the Java and Spring Boot style guides
* Use meaningful commit messages
* End all files with a newline
* Keep PR focused on a single feature or bug fix

## Development Setup

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- Git

### Local Setup

```bash
# Fork and clone the repository
git clone https://github.com/YOUR-USERNAME/isaac-treinos-api.git
cd isaac_treinos_ar_livre

# Create a feature branch
git checkout -b feature/your-feature-name

# Install dependencies
mvn install

# Run tests
mvn test

# Run the application
mvn spring-boot:run
```

## Style Guides

### Java Code Style

* Use 4 spaces for indentation
* Use camelCase for variable names
* Use PascalCase for class names
* Keep methods focused and small (< 20 lines when possible)
* Add Javadoc comments for public methods and classes

### Example
```java
/**
 * Calculates the total price of an order.
 * 
 * @param items the list of items in the order
 * @return the total price including tax
 */
public BigDecimal calculateTotal(List<OrderItem> items) {
    return items.stream()
        .map(OrderItem::getPrice)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
}
```

### Commit Messages

* Use present tense ("Add feature" not "Added feature")
* Use imperative mood ("Move cursor to..." not "Moves cursor to...")
* Limit the first line to 72 characters or less
* Reference issues and pull requests liberally after the first line

### Example
```
Add class subscription management endpoint

- Implement POST /api/subscriptions
- Add subscription validation
- Implement payment status tracking

Fixes #123
```

### Git Workflow

```bash
# Create a feature branch from main
git checkout -b feature/amazing-feature

# Make your changes and commit
git commit -m "Add amazing feature"

# Push to your fork
git push origin feature/amazing-feature

# Create a Pull Request on GitHub
```

## Testing

### Writing Tests

* Name test methods descriptively: `testShouldReturnTrueWhenCondition`
* Use Arrange-Act-Assert pattern
* Test both success and failure cases
* Aim for at least 80% code coverage

### Running Tests

```bash
# Run all tests
mvn test

# Run tests with coverage
mvn test jacoco:report

# Run specific test class
mvn test -Dtest=ClassServiceTest
```

## Documentation

* Update README.md if you change functionality
* Add comments for complex algorithms
* Keep API documentation up to date
* Update CHANGELOG for significant changes

## Additional Notes

### What Not to Do

* Don't change line `<version>` in pom.xml unless asked
* Don't add dependencies without discussing in an issue first
* Don't remove or rename public methods without a migration path
* Don't commit IDE configuration files

### Recognition

Contributors will be recognized in:
* The project README
* Release notes
* GitHub contributors page

## Questions?

Feel free to open an issue with the "question" label or contact the maintainers directly.

---

Thank you for contributing! 🚀
