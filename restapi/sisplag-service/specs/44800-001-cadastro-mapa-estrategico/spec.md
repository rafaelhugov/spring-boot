# Feature Specification: SPEC-001 — Cadastro do Mapa Estratégico

**Feature Branch**: `feature/glpi#44800-cadastro-mapa-estrategico`  
**Spec Directory**: `44800-001-cadastro-mapa-estrategico`  
**GLPI Principal / Autorizador**: [#44800](https://suporteditec.mppb.mp.br/front/ticket.form.php?id=44800)  
**Contrato de Demanda**: `docs/governanca/contrato-demanda.spec-001.yaml`  
**Created**: 2026-12-02  
**Status**: Draft (Aguardando esclarecimentos com SEPLAG antes de `$speckit-plan`)

---

## 1. Análise e Classificação das Fontes de Requisitos

| # | Fonte | Disponibilidade no Workspace | Classificação Predominante | Uso na SPEC-001 |
|---|---|---|---|---|
| 1 | Mapa Estratégico 2022–2029 do MPPB | Não localizado como arquivo | Referência institucional | Referência inicial de ciclo e elementos (`RN-MAP-004`). |
| 2 | Proposta de Telas e Regras de Negócio v4 — SEPLAG (Telas 03 e 04) | Não localizado como arquivo | Proposta de interface | Referência visual para Painel (Tela 03) e Cadastro (Tela 04). Campos exatos pendentes. |
| 3 | Questionário de Validação v0.7 respondido | Não localizado como arquivo | Pendência funcional | Conteúdo não disponível localmente; dúvidas listadas em `Clarifications`. |
| 4 | Minuta do Ato PGJ de 03/11/2026 | Não localizado como arquivo | Regra prevista em minuta normativa | **Não tratada como ato publicado**; impactos de cadastro a confirmar. |
| 5 | Reunião de 01/12/2026 (diretrizes na demanda) | Registrada na demanda GLPI #44800 | **Decisão expressamente confirmada** | Base das regras `RN-MAP-001` a `RN-MAP-005`. |
| 6 | Anotações de Daniel/DGEP | Não localizado como arquivo | Pendência funcional | Aguardando disponibilização para detalhamento operacional. |
| 7 | Planilhas de programas e ações cadastradas | Não localizado como arquivo | Pendência funcional | Aguardando disponibilização para carga inicial/dicionário de dados. |
| 8 | `Transcricoes_Reuniao_SEPLAG.md` | **Disponível** (`docs/descoberta/`) | **Fonte histórica sujeita a validação** | Contextualiza dor de pulverização (Hórus/Intranet/planilhas) e centralidade do Mapa Estratégico. |
| 9 | PGA nº 001.2026.099407 | Não localizado como arquivo | Contexto institucional | Apenas referência administrativa de contexto. |

---

## 2. Regras de Negócio (`RN-MAP-*`)

- **RN-MAP-001 — Dependência prévia para Projetos:** O futuro Cadastro de Projetos (`SPEC-002`) dependerá das informações estratégicas previamente cadastradas na `SPEC-001`.  
  *Origem:* Reunião de 01/12/2026 | *Classificação:* Decisão expressamente confirmada.
- **RN-MAP-002 — Competência de Cadastro pela SEPLAG:** A SEPLAG é a unidade responsável pelo cadastro, manutenção e vinculação dos elementos estratégicos no sistema.  
  *Origem:* Reunião de 01/12/2026 | *Classificação:* Decisão expressamente confirmada. *(Nota: demais perfis como Gestor aguardam definição de permissão.)*
- **RN-MAP-003 — Elementos fora do Mapa Estratégico:** O sistema deve permitir o cadastro de Objetivos, Programas ou Ações não vinculados ao Mapa Estratégico vigente.  
  *Origem:* Reunião de 01/12/2026 | *Classificação:* Decisão expressamente confirmada.
- **RN-MAP-004 — Referência Inicial do Ciclo 2022–2029:** O Mapa Estratégico 2022–2029 do MPPB deve ser suportado como referência inicial de planejamento.  
  *Origem:* Reunião de 01/12/2026 | *Classificação:* Decisão expressamente confirmada.
- **RN-MAP-005 — Preparação para Vínculo com Propostas:** A estrutura cadastral deve expor identificadores e estado de vigência/disponibilidade que permitam a associação posterior de propostas de projetos (`SPEC-002`).  
  *Origem:* Reunião de 01/12/2026 | *Classificação:* Decisão expressamente confirmada.
- **RN-MAP-006 — Centralização e Eliminação de Pulverização:** Os cadastros estratégicos devem substituir controles dispersos entre Intranet, Hórus e planilhas.  
  *Origem:* `Transcricoes_Reuniao_SEPLAG.md` (Falas 3, 4, 5) | *Classificação:* Fonte histórica sujeita a validação.

---

## 3. Requisitos Funcionais (`RF-MAP-*`)

- **RF-MAP-001 — Gestão de Ciclos de Planejamento:** Permitir à SEPLAG cadastrar, consultar, editar e gerenciar ciclos de planejamento (ex.: 2022–2029).
- **RF-MAP-002 — Gestão de Objetivos Estratégicos:** Permitir à SEPLAG cadastrar, consultar e manter objetivos estratégicos.
- **RF-MAP-003 — Gestão de Programas:** Permitir à SEPLAG cadastrar, consultar e manter programas.
- **RF-MAP-004 — Gestão de Ações:** Permitir à SEPLAG cadastrar, consultar e manter ações.
- **RF-MAP-005 — Associação entre Elementos Estratégicos:** Permitir vincular ciclos, objetivos estratégicos, programas e ações entre si, formando a estrutura do Mapa Estratégico.
- **RF-MAP-006 — Cadastro de Elementos Não Vinculados ao Mapa:** Permitir registrar objetivos, programas ou ações sem vínculo obrigatório com o Mapa Estratégico (`RN-MAP-003`).
- **RF-MAP-007 — Responsáveis e Gestores:** Permitir associar responsáveis e gestores aos elementos estratégicos cadastrados (origem de dados cadastrais — ex.: GEP ou cadastro local — **pendente de confirmação**).
- **RF-MAP-008 — Painel de Gestão Estratégica e Formulário de Cadastro (Telas 03 e 04):** Disponibilizar painel de consulta/manutenção (Tela 03 da Proposta v4) e formulário de cadastro/edição de objetivo, programa ou ação (Tela 04 da Proposta v4), utilizando Vue 3, Vuetify 3, Pinia, identidade visual SEPLAG, paleta institucional, responsividade e acessibilidade.
- **RF-MAP-009 — Base para Associação Futura (`SPEC-002`):** Garantir que os elementos cadastrados possuam identificadores únicos e situação (ex.: ativo/inativo) consumíveis pelo futuro módulo de propostas de projetos.

---

## 4. Modelo Conceitual (Entidades e Cardinalidades Confirmadas vs. Pendentes)

```mermaid
erDiagram
    CICLO_PLANEJAMENTO |o--o{ OBJETIVO_ESTRATEGICO : "contem (opcional por RN-MAP-003; cardinalidade exata a confirmar)"
    OBJETIVO_ESTRATEGICO }o--o{ PROGRAMA : "associa (1:N ou N:N a confirmar)"
    PROGRAMA }o--o{ ACAO : "associa (1:N ou N:N a confirmar)"
    RESPONSAVEL_GESTOR }o--o{ OBJETIVO_ESTRATEGICO : "gerencia (a confirmar)"
    RESPONSAVEL_GESTOR }o--o{ PROGRAMA : "gerencia (a confirmar)"
    RESPONSAVEL_GESTOR }o--o{ ACAO : "gerencia (a confirmar)"
    PROPOSTA_PROJETO_SPEC002 }o--o{ OBJETIVO_ESTRATEGICO : "vinculo futuro (SPEC-002)"
    PROPOSTA_PROJETO_SPEC002 }o--o{ PROGRAMA : "vinculo futuro (SPEC-002)"
    PROPOSTA_PROJETO_SPEC002 }o--o{ ACAO : "vinculo futuro (SPEC-002)"
```

**Notas de Integridade do Modelo:**
- A possibilidade de `OBJETIVO_ESTRATEGICO`, `PROGRAMA` e `ACAO` existirem **sem vínculo** com o Mapa Estratégico (`CICLO_PLANEJAMENTO` ou elemento pai) está confirmada por `RN-MAP-003`.
- As cardinalidades exatas (`1:N` vs `N:N`) entre Objetivo ↔ Programa, Programa ↔ Ação e Elementos ↔ Responsáveis/Gestores estão marcadas como **pendentes de confirmação** (não inventadas).

---

## 5. Fluxos de Utilização

```mermaid
flowchart TD
    A["SEPLAG acessa Painel de Gestão Estratégica (Tela 03)"] --> B{"Ação desejada"}
    B -->|Consultar / Filtrar| C["Visualiza Ciclos, Objetivos, Programas, Ações e Vínculos"]
    B -->|Novo Ciclo| D["Cadastra Ciclo de Planejamento (ex: 2022-2029)"]
    B -->|Novo Elemento| E["Abre Formulário de Cadastro (Tela 04)"]
    E --> F{"Vinculado ao Mapa?"}
    F -->|Sim| G["Seleciona Ciclo/Elemento Pai e Responsáveis/Gestores"]
    F -->|Não - RN-MAP-003| H["Marca como não vinculado ao Mapa e informa Responsáveis/Gestores"]
    G --> I["Salva elemento e atualiza Painel"]
    H --> I
    B -->|Manter / Editar| J["Edita dados, associações ou responsáveis e salva"]
```

---

## 6. User Stories & Critérios de Aceite (`CA-MAP-*`)

### User Story 1 — Gestão de Ciclos e Elementos do Mapa Estratégico (Priority: P1)
Como operador da **SEPLAG**, quero cadastrar e manter ciclos de planejamento, objetivos estratégicos, programas, ações e suas associações para estruturar o Mapa Estratégico institucional.

**Independent Test**: Acessar o painel (Tela 03), cadastrar um ciclo (2022–2029), um objetivo, um programa e uma ação associados, e verificar a exibição na listagem/hierarquia.

**Acceptance Scenarios**:
1. **CA-MAP-001**: **Given** usuário autenticado com perfil `SISPLAG — SEPLAG` no Painel de Gestão Estratégica, **When** cadastrar um ciclo de planejamento válido (ex.: 2022–2029), **Then** o ciclo é persistido e fica disponível para associação de objetivos e elementos.
2. **CA-MAP-002**: **Given** ciclo de planejamento existente, **When** cadastrar objetivo estratégico, programa e ação pela Tela 04 associando-os entre si e a responsáveis/gestores, **Then** os elementos e seus vínculos são persistidos e exibidos no painel.

---

### User Story 2 — Cadastro de Elementos Não Vinculados ao Mapa Estratégico (Priority: P1)
Como operador da **SEPLAG**, quero cadastrar objetivos, programas ou ações fora do Mapa Estratégico para contemplar demandas estratégicas ou setoriais não vinculadas ao mapa vigente.

**Independent Test**: Cadastrar uma ação ou programa marcando ausência de vínculo com o Mapa Estratégico e confirmar que o sistema aceita e exibe o registro corretamente.

**Acceptance Scenarios**:
3. **CA-MAP-003**: **Given** usuário `SISPLAG — SEPLAG` no formulário de cadastro (Tela 04), **When** registrar um objetivo, programa ou ação sem vínculo ao Mapa Estratégico, **Then** o sistema permite o salvamento sem exigir ciclo/elemento pai e identifica o item como não vinculado ao mapa.

---

### User Story 3 — Consulta, Manutenção e Controle de Acesso (Priority: P2)
Como operador da **SEPLAG**, quero consultar, filtrar e atualizar elementos estratégicos e seus responsáveis/gestores, mantendo integridade para futuras propostas de projetos.

**Independent Test**: Filtrar elementos no painel (Tela 03), editar um registro existente e validar restrição de escrita para perfil sem permissão de manutenção.

**Acceptance Scenarios**:
4. **CA-MAP-004**: **Given** elementos cadastrados no painel, **When** o usuário `SISPLAG — SEPLAG` aplicar filtros ou editar atributos/associações, **Then** o painel reflete os resultados filtrados e persiste as atualizações.
5. **CA-MAP-005**: **Given** usuário com perfil `SISPLAG — Consulta`, **When** acessar o Painel de Gestão Estratégica, **Then** pode visualizar os elementos conforme escopo autorizado, sem ações de criação/edição/exclusão.

### Edge Cases
- Tentativa de exclusão ou inativação de elemento estratégico já associado a outro elemento ou a futura proposta de projeto (`SPEC-002`): comportamento exato (bloqueio vs. inativação lógica) **pendente de definição**.
- Divergência entre proposta visual das Telas 03/04 e regras posteriores da SEPLAG: seguir decisão funcional confirmada e registrar pendência.

---

## 7. Matriz de Rastreabilidade

| Fonte | Regra de Negócio | Requisito Funcional | Critério de Aceite |
|---|---|---|---|
| Reunião 01/12/2026 | `RN-MAP-004` | `RF-MAP-001` | `CA-MAP-001` |
| Reunião 01/12/2026 + Proposta v4 (Telas 03/04) | `RN-MAP-002` | `RF-MAP-002`, `RF-MAP-003`, `RF-MAP-004`, `RF-MAP-005`, `RF-MAP-007`, `RF-MAP-008` | `CA-MAP-002`, `CA-MAP-004`, `CA-MAP-005` |
| Reunião 01/12/2026 | `RN-MAP-003` | `RF-MAP-006` | `CA-MAP-003` |
| Reunião 01/12/2026 | `RN-MAP-001`, `RN-MAP-005` | `RF-MAP-009` | `CA-MAP-001`, `CA-MAP-002` |
| `Transcricoes_Reuniao_SEPLAG.md` | `RN-MAP-006` | `RF-MAP-001` a `RF-MAP-008` | `CA-MAP-001` a `CA-MAP-004` |

---

## 8. Clarifications (`$speckit-clarify`) — Questões Pendentes com a SEPLAG

Scan de ambiguidade executado sobre as fontes disponíveis no workspace. Os itens abaixo **devem ser respondidos antes de iniciar `$speckit-plan`**:

1. **Fontes documentais ausentes no workspace:** Disponibilizar os arquivos da *Proposta de Telas v4 (Telas 03 e 04)*, *Questionário v0.7 respondido*, *Minuta do Ato PGJ de 03/11/2026*, *Anotações de Daniel/DGEP* e *Planilhas de programas/ações* para extração exata de campos, máscaras e validações.
2. **Cardinalidade entre elementos:** Um Programa pode estar associado a mais de um Objetivo Estratégico (`N:N`) ou pertence a apenas um (`1:N`)? A mesma dúvida aplica-se a Programa ↔ Ação e à quantidade de Responsáveis/Gestores por elemento.
3. **Origem de Responsáveis e Gestores:** Os responsáveis/gestores serão selecionados a partir da base corporativa (GEP/usuários de autorização, ex.: `ServidorAutocomplete`) ou cadastrados localmente?
4. **Ciclo de vida e exclusão:** Quando um elemento estratégico estiver vinculado a uma proposta/projeto (`SPEC-002`), o sistema deve permitir apenas inativação lógica (impedindo exclusão física) ou há regra específica na minuta?
5. **Perfis de acesso na SPEC-001:** Além de `SISPLAG — SEPLAG` (manutenção) e `SISPLAG — Administrador`, o perfil `SISPLAG — Gestor` terá permissão de edição no Mapa Estratégico ou apenas consulta?
