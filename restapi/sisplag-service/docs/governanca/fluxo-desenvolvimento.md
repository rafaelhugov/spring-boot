# Fluxo de Desenvolvimento — SISPLAG

Processo padronizado, rastreável e auditável para todas as entregas do **SISPLAG (SEPLAG/MPPB)**, compatível com **Codex**, **Claude Code** e **Gemini**.

## Visão Geral do Fluxo

```text
GLPI (Chamado + Autorização)
  └─▶ Contrato de Demanda (YAML)
        └─▶ Spec Kit (1. Constituição → 2. Spec → 3. Clarify → 4. Plan → 5. Tasks → 6. Analyze)
              └─▶ Implementação (Branch P0 + Testes)
                    └─▶ Revisão Independente & Testes de Aceite
                          └─▶ GitLab (MR + Revisão Humana)
                                └─▶ Homologação SEPLAG & Encerramento GLPI
```

## Etapas Obrigatórias

### 1. Triagem e Autorização GLPI
1. Identificar o chamado GLPI específico da demanda (vinculado ao chamado principal **GLPI #44800**).
2. Confirmar autorização explícita para execução (`REGRA-GLPI-002`). Sem acesso direto ao GLPI, registrar autorização humana mantendo `glpi.status: nao_verificado`.
3. Instanciar o [contrato-demanda.template.yaml](contrato-demanda.template.yaml) com escopo incluído, excluído e critérios de aceite.

### 2. Especificação com Spec Kit
Comandos locais verificados via CLI `specify` (`/home/rafaelhugo/.local/bin/specify`) e skills em `.agents/skills/`:
1. **Constituição:** validar alinhamento com `.specify/memory/constitution.md`.
2. **Especificação (`$speckit-specify`):** criar `spec.md` em `sisplag-web/specs/<numero-glpi>-<slug>/` (e/ou `restapi/sisplag-service/specs/<numero-glpi>-<slug>/`).
3. **Esclarecimento (`$speckit-clarify`):** resolver ambiguidades antes de planejar. Não inventar decisões funcionais.
4. **Planejamento (`$speckit-plan`):** definir arquitetura conforme o boilerplate MPPB e ponte OpenAPI (`contracts/openapi.yaml`).
5. **Tarefas (`$speckit-tasks`):** quebrar em tarefas ordenadas em `tasks.md`.
6. **Análise de consistência (`$speckit-analyze`):** verificar coerência entre contrato, `spec.md`, `plan.md` e `tasks.md`.

> **Bloqueio:** Nenhuma implementação pode iniciar enquanto requisitos essenciais permanecerem indefinidos.

### 3. Implementação e Qualidade
1. Atualizar `.specify/feature.json` no(s) monorepositório(s) afetado(s).
2. Criar a branch P0 a partir de `master` atualizada: `feature/glpi#<numero>-<slug>` ou `hotfix/glpi#<numero>-<slug>`.
3. Executar tarefas via `$speckit-implement` registrando evidências de build e testes (`npm run build`, `npm run test:run`, `mvn test`).

### 4. Revisão Independente e Testes
- O **Agente Revisor** (preferencialmente em sessão independente) audita contrato, especificação, diff e segurança.
- O **Agente de Testes** valida critérios de aceite com resultados reproduzíveis.

### 5. Integração e Homologação
- Commits (somente arquivos da demanda) e push exclusivo da branch P0 são autorizados dentro de demandas GLPI aprovadas.
- Criação de Merge Request no GitLab é autorizada após validações técnicas e revisão independente, seguindo [rastreabilidade.md](rastreabilidade.md).
- O **merge depende exclusivamente de aprovação humana**; publicação automática em produção é proibida.
- O chamado GLPI só pode ser encerrado após integração aprovada e homologação institucional (`REGRA-GLPI-005`).

### 6. Perfis e Controle de Acesso
- Os perfis inicialmente propostos estão documentados em [perfis-acesso.md](perfis-acesso.md) e dependem de cadastro no sistema corporativo de autorizações.
