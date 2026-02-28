# Frontend - Initial Implementation (MVP)

**Status:** Draft  
**Version:** 1.0.0  
**Data:** 2026-02-28  
**Architect Decisions:** Monorepo, Vue 3 + PrimeVue + Tailwind, Axios client, Composables state

---

## Quick Start

Criar aplicação Vue 3 com 5 páginas essenciais (Login, Dashboard, Classes, MySubscriptions, Payments) integrada com backend Academia API via JWT authentication. Mobile-first, responsive, Tailwind styling.

---

## Índice

- [Resumo Executivo](#resumo-executivo)
- [Estado de Implementação](#estado-de-implementação)
- [Fase 1: Core Pages](#fase-1-core-pages)
  - [Diagramas](#diagramas)
  - [Modelo de Dados (State)](#modelo-de-dados-state)
  - [API Endpoints](#api-endpoints)
  - [Funcionalidades](#funcionalidades)
  - [UI Mockups](#ui-mockups)
  - [Use Cases](#use-cases)
- [Roadmap](#roadmap)
- [Changelog](#changelog)

---

## Resumo Executivo

### Problema
Aplicação Academia API existe mas **não tem UI**. Utilizadores não conseguem aceder.

### Solução
Implementar frontend Vue 3 em monorepo, 5 páginas MVP (Login + 4 pages protegidas), integração com JWT, responsive mobile-first.

### Valor de Negócio
- ✅ Aplicação operacional e testável
- ✅ Utilizadores conseguem login e ver classes
- ✅ Fluxo de inscrição e pagamento funcional
- ✅ Base para futuras features

---

## Estado de Implementação

| Fase | Nome | Status | Progresso |
|------|------|--------|-----------|
| **1** | Core Pages (Login, Dashboard, Classes, MySubscriptions, Payments) | ⏳ Planejado | 0% |
| **2** | WebSocket Messages | ⏳ Backlog | 0% |
| **3** | Admin Dashboard | ⏳ Backlog | 0% |
| **4** | User Profiles & Settings | ⏳ Backlog | 0% |

---

# Fase 1: Core Pages (MVP)

## Diagramas

### Fluxo de Utilizador (Login → Dashboard)

```mermaid
graph TD
    A[Utilizador Acede Aplicação] -->|Sem Token| B[Página Login]
    B -->|Insere Email/Password| C[POST /api/auth/login]
    C -->|Sucesso| D[Token Guardado LocalStorage]
    D -->|Redirect| E[Dashboard]
    E -->|Navega| F{Página?}
    F -->|Classes| G[GET /api/classes]
    F -->|MySubscriptions| H[GET /api/subscriptions]
    F -->|Payments| I[GET /api/payments]
    F -->|Logout| J[Clear Token + Redirect Login]
    C -->|Erro 401| K[Toast Error + Retry Login]
```

### Arquitetura Frontend (Componentes)

```mermaid
graph LR
    A[App.vue] --> B[Router]
    B --> C[PublicLayout]
    B --> D[AppLayout Protegido]
    
    C --> E[LoginPage]
    
    D --> F[DashboardPage]
    D --> G[ClassesListPage]
    D --> H[MySubscriptionsPage]
    D --> I[PaymentsPage]
    
    F --> J[DashboardCard Componentes]
    G --> K[ClassCard + Filter]
    H --> L[SubscriptionCard]
    I --> M[PaymentHistory]
    
    N[Axios Client] -->|JWT Interceptor| O[Backend API]
    P[Composables Auth Store] --> |State| K
    P --> |State| L
```

### Estados da Aplicação (State Machine)

```mermaid
stateDiagram-v2
    [*] --> UNAUTHENTICATED
    UNAUTHENTICATED --> LOGGING_IN: submitLogin()
    LOGGING_IN --> AUTHENTICATED: token received
    LOGGING_IN --> UNAUTHENTICATED: error 401
    AUTHENTICATED --> FETCHING_DATA: route change
    FETCHING_DATA --> AUTHENTICATED: data loaded
    AUTHENTICATED --> UNAUTHENTICATED: logout()
    UNAUTHENTICATED --> [*]
```

---

## Modelo de Dados (State)

### State Management (Composables)

```javascript
// src/stores/authStore.js
export const useAuthStore = () => {
    const user = ref(null);           // { id, email, name, role, ... }
    const token = ref('');             // JWT token
    const isAuthenticated = computed(() => !!token.value);
    const loading = ref(false);
    const error = ref(null);
    
    const login = async (email, password) => { /* POST /auth/login */ };
    const logout = () => { /* Clear token */ };
    const refreshUser = async () => { /* GET /me */ };
    
    return { user, token, isAuthenticated, loading, error, login, logout, refreshUser };
};

// src/stores/classesStore.js
export const useClassesStore = () => {
    const classes = ref([]);              // Array de classes
    const selectedClass = ref(null);      // Classe selecionada para inscrição
    const loading = ref(false);
    const filters = ref({ search: '', instructor: '', day: '' });
    
    const fetchClasses = async () => { /* GET /api/classes */ };
    const getClassDetails = async (id) => { /* GET /api/classes/:id */ };
    
    return { classes, selectedClass, loading, filters, fetchClasses, getClassDetails };
};

// src/stores/subscriptionsStore.js
export const useSubscriptionsStore = () => {
    const subscriptions = ref([]);        // Minhas inscrições
    const loading = ref(false);
    
    const fetchMySubscriptions = async () => { /* GET /api/subscriptions */ };
    const subscribe = async (classId, paymentMethodId) => { /* POST /api/subscriptions */ };
    const unsubscribe = async (subscriptionId) => { /* DELETE /api/subscriptions/:id */ };
    
    return { subscriptions, loading, fetchMySubscriptions, subscribe, unsubscribe };
};

// src/stores/paymentsStore.js
export const usePaymentsStore = () => {
    const payments = ref([]);             // Histórico de pagamentos
    const loading = ref(false);
    
    const fetchPaymentHistory = async () => { /* GET /api/payments */ };
    const processPayment = async (amount, paymentMethod) => { /* POST /api/payments */ };
    
    return { payments, loading, fetchPaymentHistory, processPayment };
};
```

### Data Models (Zod Schemas)

```javascript
// src/schemas/auth.js
import { z } from 'zod';

export const LoginSchema = z.object({
    email: z.string().email('Email inválido'),
    password: z.string().min(6, 'Password min 6 caracteres')
});

export const UserSchema = z.object({
    id: z.number(),
    email: z.string().email(),
    name: z.string().min(1),
    role: z.enum(['ROLE_ADMIN', 'ROLE_INSTRUCTOR', 'ROLE_USER']),
    avatar: z.string().optional()
});

// src/schemas/classes.js
export const ClassSchema = z.object({
    id: z.number(),
    name: z.string().min(3),
    description: z.string().optional(),
    instructorId: z.number(),
    instructorName: z.string(),
    capacity: z.number().min(1),
    availableSlots: z.number(),
    price: z.number().min(0),
    schedule: z.array(z.object({
        id: z.number(),
        dayOfWeek: z.string(),
        startTime: z.string(),
        endTime: z.string()
    }))
});

export const SubscriptionSchema = z.object({
    id: z.number(),
    userId: z.number(),
    classId: z.number(),
    className: z.string(),
    instructorName: z.string(),
    enrolledDate: z.string(),
    startDate: z.string(),
    status: z.enum(['ACTIVE', 'COMPLETED', 'CANCELLED'])
});

export const PaymentSchema = z.object({
    id: z.number(),
    userId: z.number(),
    amount: z.number().min(0),
    currency: z.string().default('EUR'),
    status: z.enum(['PENDING', 'COMPLETED', 'FAILED', 'REFUNDED']),
    paymentMethod: z.string(),
    createdAt: z.string(),
    description: z.string().optional()
});
```

---

## API Endpoints

### Login & Auth

**POST /api/auth/login**
- **Autenticação:** Nenhuma (público)
- **Body:**
```json
{
    "email": "aluno@example.com",
    "password": "password123"
}
```
- **Response (200 OK):**
```json
{
    "success": true,
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "user": {
        "id": 1,
        "email": "aluno@example.com",
        "name": "João Silva",
        "role": "ROLE_USER"
    }
}
```
- **Response (401 Unauthorized):**
```json
{
    "success": false,
    "error": "Email ou password incorretos"
}
```

**GET /api/auth/me**
- **Autenticação:** Bearer JWT
- **Response (200 OK):**
```json
{
    "id": 1,
    "email": "aluno@example.com",
    "name": "João Silva",
    "role": "ROLE_USER",
    "createdAt": "2026-02-28T10:00:00Z"
}
```

---

### Classes

**GET /api/classes**
- **Autenticação:** Bearer JWT
- **Query params (opcionais):**
  - `search`: string (procura em name/description)
  - `instructorId`: number
  - `dayOfWeek`: MONDAY, TUESDAY, ...
  - `minPrice`: number
  - `maxPrice`: number
  - `page`: number (pagination)
- **Response (200 OK):**
```json
{
    "success": true,
    "data": [
        {
            "id": 1,
            "name": "Yoga Matutino",
            "description": "Aula de yoga relaxante",
            "instructorId": 2,
            "instructorName": "Maria Santos",
            "capacity": 20,
            "availableSlots": 5,
            "price": 15.00,
            "schedule": [
                {
                    "id": 1,
                    "dayOfWeek": "MONDAY",
                    "startTime": "07:00",
                    "endTime": "08:00"
                }
            ]
        }
    ],
    "totalCount": 25,
    "page": 1,
    "pageSize": 10
}
```

**GET /api/classes/{id}**
- **Autenticação:** Bearer JWT
- **Response (200 OK):** (mesmo schema de classe acima + reviews/ratings)

---

### Subscriptions

**GET /api/subscriptions**
- **Autenticação:** Bearer JWT (obrigatório)
- **Response (200 OK):**
```json
{
    "success": true,
    "data": [
        {
            "id": 1,
            "userId": 1,
            "classId": 1,
            "className": "Yoga Matutino",
            "instructorName": "Maria Santos",
            "enrolledDate": "2026-02-20T10:00:00Z",
            "startDate": "2026-03-01T07:00:00Z",
            "status": "ACTIVE"
        }
    ]
}
```

**POST /api/subscriptions**
- **Autenticação:** Bearer JWT
- **Body:**
```json
{
    "classId": 1,
    "paymentMethodId": 5
}
```
- **Response (201 Created):**
```json
{
    "success": true,
    "subscriptionId": 1,
    "message": "Inscrição criada com sucesso"
}
```
- **Response (400 Bad Request):**
```json
{
    "success": false,
    "error": "Sem vagas disponíveis"
}
```

**DELETE /api/subscriptions/{id}**
- **Autenticação:** Bearer JWT
- **Response (200 OK):**
```json
{
    "success": true,
    "message": "Inscrição cancelada"
}
```

---

### Payments

**GET /api/payments**
- **Autenticação:** Bearer JWT
- **Response (200 OK):**
```json
{
    "success": true,
    "data": [
        {
            "id": 1,
            "amount": 15.00,
            "currency": "EUR",
            "status": "COMPLETED",
            "paymentMethod": "CREDIT_CARD",
            "description": "Yoga Matutino - 1 mês",
            "createdAt": "2026-02-20T14:30:00Z"
        }
    ]
}
```

**POST /api/payments**
- **Autenticação:** Bearer JWT
- **Body:**
```json
{
    "classId": 1,
    "amount": 15.00,
    "paymentMethodId": 5,
    "stripePaymentIntentId": "pi_123456789"
}
```
- **Response (200 OK):**
```json
{
    "success": true,
    "paymentId": 1,
    "status": "COMPLETED"
}
```

---

## Funcionalidades

### Login Page (public)

**User Stories:**
- US1: Como utilizador não autenticado, quero fazer login com email/password
- US2: Como utilizador não autenticado, quero ver mensagens de erro claras
- US3: Como utilizador, quero que token seja guardado (localStorage)
- US4: Como utilizador autenticado, quero ser redirectado para Dashboard

**Validações:**
- Email: formato válido (z.string().email())
- Password: mínimo 6 caracteres
- Backend: email/password corretos (HTTP 401)

**Estados UI:**
- ✅ Default: Form vazio com 2 inputs
- ⏳ Loading: Botão desativado, spinner no botão
- ❌ Error: Toast vermelho com mensagem de erro
- ✅ Success: Redirect para Dashboard

**Business Rules:**
- Token guardado em `localStorage['isaac-token']`
- JWT expiração: 24h (backend configura)
- Sessão: Se token expirado no request → logout automático

---

### Dashboard Page (protegido)

**User Stories:**
- US1: Como utilizador autenticado, quero ver resumo do meu perfil (nome, email, role)
- US2: Como utilizador, quero ver número total de classes que me inscrevi
- US3: Como utilizador, quero ver próximas 3 classes com agenda
- US4: Como utilizador, quero quick-access para navegar a ClassesList/MySubscriptions/Payments

**Comportamento:**
- GET /api/me (carregar utilizador)
- GET /api/subscriptions (últimas 3 inscrições ativas)
- GET /api/classes (próximas aulas)

**Estados UI:**
- ⏳ Loading: Skeletons nas cards
- ❌ Error: Toast com retry button
- ✅ Loaded: Cards com dados

---

### Classes List Page (protegido)

**User Stories:**
- US1: Como utilizador, quero ver listagem de todas as classes disponíveis
- US2: Como utilizador, quero filtrar classes por (search, instrutor, dia semana, preço)
- US3: Como utilizador, quero ver detalhes de classe (nome, instrutor, horário, vagas, preço)
- US4: Como utilizador, quero clicar botão "Inscrever-me" para me inscrever

**Validações:**
- ClassCard obrigatório: id, name, instructorName, capacity, availableSlots, price, schedule
- Filtros: Opcionais, atualizam listagem em real-time (debounced)
- Pagination: Limit 10 por página

**Comportamento Inscrição:**
- Click "Inscrever-me" → Abre Modal de Confirmação
- Modal mostra: Nome classe, data, preço, termos
- User confirma → POST /api/subscriptions
- Sucesso → Toast + Refresh lista (remove classe se no-slots)
- Erro → Toast erro (ex: "Já inscrito", "Sem vagas", etc)

---

### My Subscriptions Page (protegido)

**User Stories:**
- US1: Como utilizador, quero ver minhas inscrições ativas
- US2: Como utilizador, quero ver data de inscrição + data da aula
- US3: Como utilizador, quero cancelar inscrição (com confirmação)
- US4: Como utilizador, quero ver status da inscrição (ACTIVE/COMPLETED/CANCELLED)

**Comportamento Cancelamento:**
- Click "Cancelar" → Modal de confirmação (mostra multa se < 24h antes)
- Confirma → DELETE /api/subscriptions/{id}
- Sucesso → Remove linha da tabela + Toast

---

### Payments Page (protegido)

**User Stories:**
- US1: Como utilizador, quero ver histórico de meus pagamentos
- US2: Como utilizador, quero ver valor, data, status, método
- US3: Como utilizador, quero filtrar por status (PENDING, COMPLETED, FAILED, REFUNDED)

**Tabela Payments:**
- Colunas: Data | Descrição | Valor | Status | Método Pagamento
- Status cores: COMPLETED=verde, PENDING=amarelo, FAILED=vermelho, REFUNDED=cinza
- Sem paginação para MVP (mostrar últimos 50)

---

## UI Mockups

### Layout Geral (App Principal)

```
┌────────────────────────────────────────────────────────┐
│  Isaac Treinos 🏋️  [Dashboard] [Classes] [Sub] [Pay]   │  ← Header
│                                              [Profile▼] │
├────────────────────────────────────────────────────────┤
│                                                        │
│                   Conteúdo Página                      │
│                   (Dinâmico)                           │
│                                                        │
└────────────────────────────────────────────────────────┘
```

### Desktop - Login Page

```
┌──────────────────────────────────────────────────────┐
│                                                      │
│                   Isaac Treinos 🏋️                   │
│                   Personal Training                  │
│                                                      │
│              ┌─────────────────────┐                 │
│              │  Login              │                 │
│              ├─────────────────────┤                 │
│              │ Email:              │                 │
│              │ [_____@______.com]  │                 │
│              │                     │                 │
│              │ Password:           │                 │
│              │ [________]          │                 │
│              │                     │                 │
│              │ [Entrar]            │                 │
│              └─────────────────────┘                 │
│                                                      │
└──────────────────────────────────────────────────────┘
```

### Mobile - Login Page

```
┌──────────────────────┐
│ Isaac Treinos 🏋️     │
│                      │
│                      │
│ Email:               │
│ [____________]       │
│                      │
│ Password:            │
│ [____________]       │
│                      │
│       [Entrar]       │
│                      │
└──────────────────────┘
```

### Desktop - Dashboard Page

```
┌─────────────────────────────────────────────────────────────┐
│ Isaac Treinos 🏋️  [Dashboard][Classes][Subscr][Payments]    │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  Bem-vindo, João Silva!                      [Logout]       │
│                                                             │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐         │
│  │ Inscrições  │  │   Classes   │  │  Pagamentos │         │
│  │      5      │  │      8      │  │  €245,00    │         │
│  └─────────────┘  └─────────────┘  └─────────────┘         │
│                                                             │
│  Próximas Aulas:                                            │
│  ┌──────────────────────────────────────────────────────┐   │
│  │ Yoga Matutino | Maria Santos | Seg 07:00 | 5 vagas  │   │
│  ├──────────────────────────────────────────────────────┤   │
│  │ CrossFit PM | João Costa | Seg 18:00 | 3 vagas      │   │
│  ├──────────────────────────────────────────────────────┤   │
│  │ Pilates | Ana Silva | Ter 10:00 | 8 vagas           │   │
│  └──────────────────────────────────────────────────────┘   │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

### Desktop - Classes List Page

```
┌─────────────────────────────────────────────────────────────┐
│ Isaac Treinos 🏋️  [Dashboard][Classes][Subscr][Payments]    │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│ Procurar: [______________] Instrutor: [dropdown▼]          │
│ Dia: [dropdown▼] Min: [€__] Max: [€__]  [Filtrar]         │
│                                                             │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │ YOGA MATUTINO                 [€15 | 5 vagas]          │ │
│ │ Maria Santos                                            │ │
│ │ Seg/Qua/Sex 07:00-08:00                                │ │
│ │ Aula respiratória e relaxante                          │ │
│ │                                [Inscrever-me]          │ │
│ └─────────────────────────────────────────────────────────┘ │
│                                                             │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │ CROSSFIT PM                   [€20 | 3 vagas]          │ │
│ │ João Costa                                              │ │
│ │ Ter/Qui 18:00-19:30                                     │ │
│ │ Treino funcional intenso                               │ │
│ │                                [Inscrever-me]          │ │
│ └─────────────────────────────────────────────────────────┘ │
│                                                             │
│ [« Anterior] Página 1 de 3 [Próximo »]                     │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

### Modal - Inscrição Confirmation

```
┌─────────────────────────────────────┐
│ Confirmar Inscrição                 │
├─────────────────────────────────────┤
│                                     │
│ Yoga Matutino                       │
│ Instrutor: Maria Santos             │
│ Data: Seg, 03 Mar 2026 | 07:00      │
│ Preço: €15,00                       │
│                                     │
│ Termos: Cancelamento até 24h        │
│ antes sem penalidade.               │
│                                     │
│ [ Cancelar ] [ Confirmar ]          │
│                                     │
└─────────────────────────────────────┘
```

### Desktop - My Subscriptions Page

```
┌─────────────────────────────────────────────────────────────┐
│ Isaac Treinos 🏋️  [Dashboard][Classes][Subscr][Payments]    │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│ Minhas Inscrições (5)                                       │
│                                                             │
│ ┌──────────────────────────────────────────────────────┐   │
│ │ CLASSE          │ INSTRUTOR     │ DATA     │ STATUS   │   │
│ ├──────────────────────────────────────────────────────┤   │
│ │ Yoga Matutino   │ Maria Santos  │ 03-03    │ ✅ACTIVE│   │
│ │                 │               │          │ [Cancel]│   │
│ ├──────────────────────────────────────────────────────┤   │
│ │ CrossFit PM     │ João Costa    │ 04-03    │ ✅ACTIVE│   │
│ │                 │               │          │ [Cancel]│   │
│ ├──────────────────────────────────────────────────────┤   │
│ │ Pilates         │ Ana Silva     │ 01-03    │ ✅ACTIVE│   │
│ │                 │               │          │ [Cancel]│   │
│ └──────────────────────────────────────────────────────┘   │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

### Desktop - Payments History Page

```
┌─────────────────────────────────────────────────────────────┐
│ Isaac Treinos 🏋️  [Dashboard][Classes][Subscr][Payments]    │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│ Histórico de Pagamentos                                     │
│                                                             │
│ ┌──────────────────────────────────────────────────────┐   │
│ │ DATA       │ DESCRIÇÃO       │ VALOR │ STATUS       │   │
│ ├──────────────────────────────────────────────────────┤   │
│ │ 28-02-2026 │ Yoga Matutino   │ €15   │ ✅ COMPLETED │   │
│ ├──────────────────────────────────────────────────────┤   │
│ │ 27-02-2026 │ CrossFit PM     │ €20   │ ✅ COMPLETED │   │
│ ├──────────────────────────────────────────────────────┤   │
│ │ 26-02-2026 │ Pilates         │ €18   │ ✅ COMPLETED │   │
│ ├──────────────────────────────────────────────────────┤   │
│ │ 25-02-2026 │ Yoga Matutino   │ €15   │ ⏳ PENDING    │   │
│ └──────────────────────────────────────────────────────┘   │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## Use Cases

### UC1: User Login

**Ator:** Utilizador Não Autenticado

**Pré-condições:**
- Utilizador tem email/password registados
- Aplicação está rodando

**Fluxo Principal:**
1. Utilizador acede `http://localhost:5173`
2. Sistema redireciona para `/login` (sem token)
3. Utilizador insere email e password no form
4. Clica botão "Entrar"
5. Sistema valida campos (client-side Zod)
6. Sistema chama `POST /api/auth/login {email, password}`
7. Backend retorna `{success: true, token, user}`
8. Sistema armazena token em `localStorage['isaac-token']`
9. Sistema armazena user em `useAuthStore`
10. Sistema redireciona para `/dashboard`
11. Dashboard carrega dados do utilizador

**Fluxo Alternativo - Email/Password Inválido:**
- Em passo 7, backend retorna `{success: false, error: "..."}` (HTTP 401)
- Sistema mostra Toast erro: "Email ou password incorretos"
- Form volta ao estado default
- Utilizador pode retry

**Fluxo Alternativo - Validação Client-side Falha:**
- Em passo 5, validação Zod falha (email inválido, password < 6 chars)
- Sistema mostra erro inline no campo
- Botão "Entrar" fica desativado
- Utilizador ajusta e retry

**Pós-condições:**
- ✅ Utilizador autenticado
- ✅ Token em localStorage
- ✅ User info em store
- ✅ Pode aceder páginas protegidas

---

### UC2: View My Classes & Subscriptions

**Ator:** Utilizador Autenticado

**Pré-condições:**
- Utilizador logado (token válido)
- Tem pelo menos 1 inscrição ativa

**Fluxo Principal:**
1. Utilizador clica menu "Classes"
2. Sistema navega para `/classes`
3. Sistema chama `GET /api/classes` com filtros default
4. Backend retorna array de 25 classes (paginated, 10 por página)
5. Sistema renderiza ClassCard para cada classe
6. Utilizador vê lista com: nome, instrutor, horários, vagas, preço
7. Utilizador clica "Inscrever-me" em classe desejada
8. Sistema abre Modal de Confirmação
9. Utilizador confirma
10. Sistema chama `POST /api/subscriptions {classId, paymentMethodId: null}`
11. Backend cria subscription e retorna `{success: true}`
12. Sistema mostra Toast verde: "Inscrição com sucesso!"
13. Sistema remove classe da listagem (se já inscrito ou sem vagas)

**Fluxo Alternativo - Sem Vagas:**
- Em passo 10, backend retorna HTTP 400: `{success: false, error: "Sem vagas"}`
- Sistema mostra Toast vermelho
- ClassCard mostra "Sem vagas" e botão fica desativado

**Fluxo Alternativo - Já Inscrito:**
- Backend retorna HTTP 400: `{success: false, error: "Já inscrito"}`
- Toast: "Já está inscrito nesta classe"

**Pós-condições:**
- ✅ Utilizador vê classes disponíveis
- ✅ Pode se inscrever
- ✅ Inscrição aparece em "My Subscriptions"

---

### UC3: Cancel Subscription

**Ator:** Utilizador Autenticado

**Pré-condições:**
- Utilizador navegou para `/my-subscriptions`
- Tem pelo menos 1 inscrição ativa

**Fluxo Principal:**
1. Sistema carrega `GET /api/subscriptions`
2. Mostra tabela com inscrições ativas
3. Utilizador clica botão "Cancelar" numa inscrição
4. Sistema abre Modal de Confirmação (mostra: classe, data, multa se aplica)
5. Utilizador confirma
6. Sistema chama `DELETE /api/subscriptions/{id}`
7. Backend marca subscription como CANCELLED
8. Backend liberta vaga na classe
9. Backend retorna `{success: true}`
10. Sistema remove linha da tabela
11. Sistema mostra Toast: "Inscrição cancelada"

**Fluxo Alternativo - Muito Perto da Aula (< 24h):**
- Em passo 4, Modal mostra aviso: "Cancelamento com menos de 24h antes. Multa: €5.00"
- Utilizador ainda consegue confirmar

**Fluxo Alternativo - Erro Backend:**
- Em passo 9, backend retorna HTTP 400/500
- Sistema mostra Toast vermelho com erro

**Pós-condições:**
- ✅ Inscrição cancelada
- ✅ Vaga liberada
- ✅ Utilizador não vê classe em "My Subscriptions"

---

### UC4: View Payment History

**Ator:** Utilizador Autenticado

**Pré-condições:**
- Utilizador navegou para `/payments`
- Tem pelo menos 1 pagamento efetuado

**Fluxo Principal:**
1. Sistema chama `GET /api/payments`
2. Backend retorna array de pagamentos (últimos 50)
3. Sistema renderiza tabela com: data, descrição, valor, status, método
4. Status é colorido: verde (COMPLETED), amarelo (PENDING), vermelho (FAILED)
5. Utilizador vê histórico completo

**Pós-condições:**
- ✅ Utilizador vê histórico de pagamentos
- ✅ Consegue filter por status (opcional para MVP)

---

## Acceptance Criteria

### Login Page
- [ ] Utilizador consegue inserir email e password
- [ ] Validação Zod marca campos inválidos (email, password < 6 chars)
- [ ] Botão "Entrar" desativado enquanto loading
- [ ] POST /api/auth/login chamado com dados corretos
- [ ] Token guardado em localStorage
- [ ] Utilizador redirectado para /dashboard após login bem-sucedido
- [ ] Toast erro mostrando mensagem backend se falha
- [ ] Logout limpa localStorage e redireciona para /login

### Dashboard Page
- [ ] Carrega GET /api/me e mostra user name e email
- [ ] Mostra cards com: Total Inscrições, Total Classes, Total Gasto
- [ ] Mostra próximas 3 aulas com: nome, instrutor, data, vagas
- [ ] Quick-access buttons para Classes, MySubscriptions, Payments
- [ ] Responsivo em mobile (cards stack verticalmente)

### Classes List Page
- [ ] GET /api/classes chamado ao carregar página
- [ ] Mostra grid/list de classes com informações
- [ ] Filtros funcionam (search, instrutor, dia, preço)
- [ ] Pagination: mostra 10 classes por página
- [ ] Botão "Inscrever-me" abre modal de confirmação
- [ ] POST /api/subscriptions chamado ao confirmar
- [ ] Toast sucesso/erro após resposta backend
- [ ] Responsivo em mobile

### My Subscriptions Page
- [ ] Mostra tabela com inscrições ativas
- [ ] Colunas: classe, instrutor, data, status, ações
- [ ] Botão "Cancelar" abre modal de confirmação
- [ ] DELETE /api/subscriptions/{id} chamado ao confirmar
- [ ] Linha removida da tabela após sucesso
- [ ] Toast sucesso/erro

### Payments Page
- [ ] Mostra tabela com histórico de pagamentos
- [ ] Colunas: data, descrição, valor, status, método
- [ ] Status colorido (green/yellow/red por tipo)
- [ ] Mostra últimos 50 pagamentos (sem pagination MVP)

### Geral
- [ ] Aplicação responsiva mobile first (testado em 375px, 768px, 1024px)
- [ ] Navs funcionam (link ativo destacado)
- [ ] Logout button funciona (limpa token, redireciona login)
- [ ] 401/authentication errors tratados (redirect login)
- [ ] Toasts mostram success/error mensagens claras
- [ ] Loading states (spinners, skeletons) durante requests
- [ ] Sem console.log no código produção

---

## Roadmap

- ✅ **Fase 1 (MVP - 1-2 semanas):** Login, Dashboard, Classes, MySubscriptions, Payments
- 🚧 **Fase 2 (v1.1 - 1 semana):** WebSocket Messages, User Profile, Settings
- ⏳ **Fase 3 (v1.2 - 2 semanas):** Admin Dashboard, Reports, Analytics
- 💡 **Fase 4 (Backlog):** Mobile App (React Native), Advanced Filtering, Recommendations

---

## Changelog

### v1.0.0 (2026-02-28)
**Added:**
- Initial MVP frontend setup (Vue 3)
- Login & Authentication (JWT)
- Dashboard with overview
- Classes listing with filters
- My Subscriptions management
- Payment history view
- Responsive design (mobile-first)
- Axios HTTP client with JWT interceptor
- Zod validation schemas
- Basic error handling & toasts

**Technical:**
- Monorepo structure (backend + frontend)
- PrimeVue components
- Tailwind CSS styling
- Vue Router for navigation
- Composables for state management
- Environment variables for API URL
