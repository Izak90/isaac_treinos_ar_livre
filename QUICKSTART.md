# Isaac Treinos API - Quick Start Guide

## Início Rápido

### 1. Pré-requisitos
- Java 17 ou superior
- Maven 3.6 ou superior
- Git

### 2. Clonar o Repositório
```bash
git clone <repository-url>
cd isaac_treinos_ar_livre
```

### 3. Compilar o Projeto
```bash
mvn clean compile
```

### 4. Executar a Aplicação
```bash
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080/api`

### 5. Acessar a Documentação Swagger
```
http://localhost:8080/swagger-ui.html
```

## Endpoints Principais

### 🔐 Autenticação
- **POST** `/api/auth/login` - Login
- **POST** `/api/auth/register` - Registrar novo aluno

### 👥 Alunos e Perfil
- **GET** `/api/students/profile` - Meu perfil
- **PUT** `/api/students/profile` - Atualizar perfil

### 📚 Turmas
- **GET** `/api/classes` - Listar turmas disponíveis
- **GET** `/api/classes/{id}` - Detalhes da turma
- **GET** `/api/classes/available` - Turmas com vagas (admin)
- **POST** `/api/admin/classes` - Criar turma (admin)
- **POST** `/api/admin/classes/{classId}/students/{studentId}` - Adicionar aluno (admin)

### 📋 Subscrições
- **GET** `/api/subscriptions/my-subscriptions` - Minhas subscrições
- **POST** `/api/subscriptions` - Criar subscrição
- **GET** `/api/subscriptions/class/{classId}` - Alunos de uma turma (admin)
- **GET** `/api/subscriptions/unpaid` - Pendências (admin)
- **PUT** `/api/subscriptions/{id}/mark-paid` - Marcar como pago (admin)

### 💬 Mensagens
- **GET** `/api/messages/class/{classId}` - Mensagens da turma
- **GET** `/api/messages/private/{userId}` - Mensagens privadas
- **GET** `/api/messages/unread` - Não lidas
- **PUT** `/api/messages/{id}/mark-read` - Marcar como lida

### 💳 Pagamentos
- **POST** `/api/payments/create-intent` - Criar pagamento
- **POST** `/api/payments/confirm` - Confirmar pagamento
- **POST** `/api/payments/refund/{paymentId}` - Reembolso (admin)

### 📢 Promoções
- **GET** `/api/promotions/active` - Promoções ativas
- **POST** `/api/promotions` - Criar promoção (admin)
- **PUT** `/api/promotions/{id}` - Editar promoção (admin)
- **DELETE** `/api/promotions/{id}` - Deletar promoção (admin)

### 🔗 Referências
- **POST** `/api/referrals` - Convidar pessoa
- **GET** `/api/referrals` - Meus convites
- **GET** `/api/referrals/pending` - Convites pendentes
- **PUT** `/api/referrals/{id}/accept` - Aceitar convite
- **PUT** `/api/referrals/{id}/decline` - Recusar convite

### 💻 WebSocket (Chat em Tempo Real)
- **Endpoint**: `/api/ws`
- **Tópico de classe**: `/topic/class/{classId}` (broadcast)
- **Fila privada**: `/queue/private/{userId}` (ponto a ponto)

## Credenciais Padrão (Desenvolvimento)

### Admin
- **Email**: admin@isaactreinos.com
- **Senha**: admin123

*(Será criado na primeira execução)*

## Configuração de Ambiente

Crie um arquivo `.env` na raiz do projeto (opcional):

```env
JWT_SECRET=SecretKey123456789SecretKey123456789SecretKey123456789
JWT_EXPIRATION=86400000
STRIPE_API_KEY=your_stripe_key_here
OPENAI_API_KEY=your_openai_key_here
```

## Banco de Dados

### Desenvolvimento (H2 - In-Memory)
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (deixe em branco)

### Produção (PostgreSQL)
Edite `application.yml` e configure:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/isaac_treinos
    username: postgres
    password: sua_senha
```

## Estrutura de Pastas

```
src/
├── main/
│   ├── java/com/isaactreinos/api/
│   │   ├── controller/       # REST Controllers
│   │   ├── service/          # Lógica de negócio
│   │   ├── repository/       # Data Access
│   │   ├── model/            # Entidades JPA
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── security/         # JWT e autenticação
│   │   ├── config/           # Configurações
│   │   ├── websocket/        # WebSocket para chat
│   │   └── ai/               # Agentes AI
│   └── resources/
│       └── application.yml   # Configuração da aplicação
└── test/
    └── java/                 # Testes unitários
```

## Próximas Funcionalidades

- [ ] Frontend com React/Vue
- [ ] Mobile app (Flutter/React Native)
- [ ] Agentes IA completos
- [ ] Dashboard de análises
- [ ] Notificações em tempo real
- [ ] Sistema de avaliações
- [ ] Integração com calendário

## Troubleshooting

### Erro de compilação JWT
Se receber erro sobre `parserBuilder()`, certifique-se de usar a versão correta do JJWT (0.12.3+).

### Porta 8080 já em uso
```bash
# Use uma porta diferente
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

### Erro de conexão com banco de dados
O H2 é in-memory, não requer configuração extra. Se usar PostgreSQL, instale e configure o servidor.

## Contribuindo

1. Crie uma branch para sua feature
2. Commit suas mudanças
3. Push para a branch
4. Abra um Pull Request

## Suporte

Contato: isaac@treinos.com

---

Desenvolvido com ❤️ para Isaac Treinos
