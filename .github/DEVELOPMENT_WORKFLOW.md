# Workflow Desenvolvimento Academia API

## Como desenvolver uma feature:

1. **Discovery** (Product Owner)
   - Define requisito
   - Exemplo: "Quero restrição de vagas por classe"

2. **Spec** (QA/BA)
   - Cria `.github/specs/[feature].md`
   - Consulta BD existente
   - Define endpoints, validações, UI

3. **Implementation** (Backend Dev)
   - Follows spec exactly
   - Cria Controller, Service, Repository
   - Tests

4. **Review** (Code Reviewer)
   - Valida contra spec
   - Verifica padrões Spring

5. **Merge & Deploy**