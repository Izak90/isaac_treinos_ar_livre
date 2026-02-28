# Isaac Treinos - Academia API

Uma API Java Spring Boot robusta para gerenciar uma academia de personal training com inteligência artificial integrada.

## Características

### Gestão de Alunos
- Registro de novos alunos
- Autenticação e autorização com JWT
- Perfil de aluno com acesso de visualização apenas
- Gerenciamento de alunos por turma

### Gestão de Turmas
- Criar e gerenciar turmas (máximo 8 alunos por turma)
- Adicionar/remover alunos de turmas
- Visualizar turmas disponíveis
- Atribuir horários às turmas

### Gestão de Subscrições
- Subscrições mensais, trimestrais e anuais
- Rastreamento de pagamentos
- Gestão de mensalidades
- Relatórios de pagamentos pendentes

### Mensagens e Chat
- Chat por turma (todos os alunos e admin)
- Mensagens privadas entre alunos e admin
- Marcação de mensagens como lidas
- Histórico de mensagens

### Funcionalidades Adicionais
- Horários disponíveis para cada turma
- Biblioteca de treinos por turma
- Promoções e notícias
- Programa de referência para alunos
- Integração com Stripe para pagamentos

## Stack Tecnológico

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** com JWT
- **JPA/Hibernate**
- **H2 Database** (Desenvolvimento) / PostgreSQL (Produção)
- **Stripe API** para pagamentos
- **OpenAI API** para agentes AI
- **WebSocket** para chat em tempo real
- **Lombok** para redução de boilerplate

## Projeto com Agentes AI

O projeto está preparado para integração de três tipos de agentes AI:

1. **Agente Arquiteto**: Gerencia a estrutura geral da aplicação
2. **Agente Funcional**: Implementa funcionalidades específicas
3. **Agente Técnico**: Lida com otimizações técnicas e performance

## Estrutura do Projeto

```
src/main/java/com/isaactreinos/api/
├── controller/        # Controladores REST
├── service/          # Lógica de negócio
├── repository/       # Acesso a dados
├── model/            # Entidades JPA
├── dto/              # Data Transfer Objects
├── security/         # Configuração de segurança
├── config/           # Configurações gerais
├── websocket/        # Suporte WebSocket para chat
└── ai/               # Integração com agentes AI
```

## Entities Principais

### User
- Usuário da aplicação (Admin ou Student)
- Email, senha, nome, telefone
- Controle de atividade

### Class
- Turma/grupo de aulas
- Máximo 8 alunos
- Horários associados

### Subscription
- Subscrição de aluno a uma turma
- Tipo: MONTHLY, QUARTERLY, ANNUAL
- Rastreamento de pagamentos

### Schedule
- Horário de aula
- Dia da semana, hora de início/fim
- Local

### Workout
- Treino/exercício
- Descrição, duração
- Associado a uma turma

### Message
- Mensagem de chat
- Suporta mensagens de turma e privadas
- Marcação de leitura

### Promotion
- Promoção ou novidade
- Período de validade
- Imagem/descrição

### Referral
- Programa de referência
- Rastreamento de convites
- Status: PENDING, ACCEPTED, DECLINED

### Payment
- Pagamento de subscrição
- Integração com Stripe
- Status: PENDING, COMPLETED, FAILED, REFUNDED

## API Endpoints

### Autenticação
- `POST /api/auth/login` - Login
- `POST /api/auth/register` - Registro de novo aluno

### Turmas (Admin)
- `POST /api/admin/classes` - Criar turma
- `GET /api/admin/classes` - Listar todas as turmas
- `GET /api/admin/classes/available` - Turmas com vagas
- `GET /api/admin/classes/{id}` - Detalhes da turma
- `POST /api/admin/classes/{classId}/students/{studentId}` - Adicionar aluno
- `DELETE /api/admin/classes/{classId}/students/{studentId}` - Remover aluno

### Subscrições
- `POST /api/subscriptions` - Criar subscrição
- `GET /api/subscriptions/my-subscriptions` - Minhas subscrições
- `GET /api/subscriptions/class/{classId}` - Alunos de uma turma
- `GET /api/subscriptions/unpaid` - Subscrições não pagas (Admin)
- `PUT /api/subscriptions/{id}/mark-paid` - Marcar como pago (Admin)

### Mensagens
- `GET /api/messages/class/{classId}` - Mensagens de turma
- `GET /api/messages/private/{userId}` - Mensagens privadas
- `GET /api/messages/unread` - Mensagens não lidas
- `PUT /api/messages/{id}/mark-read` - Marcar como lida

## Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.6+

### Desenvolvimento

```bash
# Clone o repositório
git clone <repo-url>

# Navegue até o diretório
cd isaac_treinos_ar_livre

# Compile o projeto
mvn clean compile

# Execute a aplicação
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080/api`

A UI do Swagger estará em `http://localhost:8080/swagger-ui.html`

### Banco de Dados

No desenvolvimento, usamos H2 (in-memory). Para acessar o console H2:
`http://localhost:8080/h2-console`

Para produção, configure as variáveis de ambiente para PostgreSQL.

## Configuração

Edite `src/main/resources/application.yml` para configurar:

- **JWT_SECRET**: Chave secreta para tokens JWT
- **STRIPE_API_KEY**: Chave da API Stripe
- **OPENAI_API_KEY**: Chave da API OpenAI
- **Banco de dados**: URL, usuário, senha

## Próximas Fases

1. **WebSocket e Chat em Tempo Real**: Implementar suporte completo para chat em tempo real
2. **Integração de Pagamentos**: Completar integração com Stripe
3. **Agentes AI**: Implementar os três agentes AI (Arquiteto, Funcional, Técnico)
4. **Frontend**: Desenvolver interface web/mobile
5. **Notificações**: Implementar sistema de notificações
6. **Analytics**: Dashboard com estatísticas e relatórios

## Contribuindo

1. Criar uma branch para a feature (`git checkout -b feature/AmazingFeature`)
2. Commit das mudanças (`git commit -m 'Add some AmazingFeature'`)
3. Push para a branch (`git push origin feature/AmazingFeature`)
4. Abrir um Pull Request

## Licença

Este projeto está sob a licença MIT.

## Autor

Isaac - Personal Trainer

## Suporte

Para suporte, envie um email para isaac@treinos.com ou abra uma issue no repositório.
