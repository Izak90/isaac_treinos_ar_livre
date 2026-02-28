# Security Policy

## Reporting a Vulnerability

If you discover a security vulnerability in Isaac Treinos API, please **do not** open a public GitHub issue. Instead, please email security@isaactreinos.com with the following information:

- Description of the vulnerability
- Steps to reproduce (if applicable)
- Potential impact
- Suggested fix (if you have one)

## Security Best Practices

### API Security
- Always use HTTPS in production
- Keep JWT secrets secure and rotate regularly
- Never commit API keys or secrets to version control
- Use environment variables for sensitive configuration

### Database Security
- Always set a strong password for database access
- Use encrypted connections for production databases
- Regularly backup your database
- Implement proper access controls

### Dependencies
- Keep all dependencies up to date
- Review security advisories regularly
- Use dependency checking tools (e.g., OWASP Dependency-Check)

## Supported Versions

| Version | Supported |
|---------|-----------|
| 1.x | ✅ Yes |

## Security Updates

Security updates will be released as patches. Please keep your installation up to date:

```bash
git pull origin main
mvn clean install
```

## Third-Party Services

This application integrates with:
- **Stripe API** for payment processing
- **OpenAI API** for AI features

Review their security policies before using these integrations.

## Questions

For security-related questions, please contact: security@isaactreinos.com
