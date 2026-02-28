# Frontend - Isaac Treinos Web

## Setup

```bash
cd frontend
npm install
npm run dev
```

Acessa em `http://localhost:5173`

## Build

```bash
npm run build
```

Saída em `frontend/dist/`

## Configuração

Cria `.env.local` baseado em `.env.example`:

```env
VITE_API_URL=http://localhost:8080/api
```

## Estrutura

- `src/pages/` - Páginas (Login, Dashboard, Classes, etc)
- `src/components/` - Componentes reutilizáveis
- `src/stores/` - Composables para state (Auth, Classes, etc)
- `src/api/` - Cliente Axios com JWT interceptor
- `src/router/` - Vue Router com proteção de rotas
- `src/schemas/` - Validação Zod

## Stack

- Vue 3 Composition API
- Vite.js (build)
- Tailwind CSS
- Axios
- Zod
- Vue Router

## Páginas Implementadas

✅ Login - Autenticação JWT
✅ Dashboard - Resumo de inscrições e classes
✅ Classes List - Listagem com filtros e inscrição
✅ My Subscriptions - Gestão de inscrições
✅ Payments - Histórico de pagamentos
