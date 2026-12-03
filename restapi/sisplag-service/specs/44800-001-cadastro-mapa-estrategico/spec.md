# Feature Specification: SPEC-001 — Cadastro do Mapa Estratégico

**Feature Branch**: `feature/glpi#44800-cadastro-mapa-estrategico`  
**Spec Directory**: `44800-001-cadastro-mapa-estrategico`  
**GLPI Principal / Autorizador**: [#44800](https://suporteditec.mppb.mp.br/front/ticket.form.php?id=44800)  
**Contrato de Demanda**: `docs/governanca/contrato-demanda.spec-001.yaml`  
**Created**: 2026-12-02  
**Updated**: 2026-12-02 (pós-análise integral das fontes em `docs/descoberta/`)  
**Status**: Draft Refinado (Restam 3 pendências objetivas para fechar antes de `$speckit-plan`)

---

## 1. Análise e Classificação das Fontes de Requisitos

| # | Fonte (`mppb-vue/sisplag-web/docs/descoberta/`) | Situação | Classificação Predominante | Achados para a SPEC-001 |
|---|---|---|---|---|
| 1 | `MAPA ESTRATEGICO 2022-2029.pdf` | Disponível (PDF gráfico/imagem) | Referência institucional | Ciclo inicial 2022–2029 confirmado; conteúdo visual não extraível via texto (`pdftotext` vazio). |
| 2 | `SISPLAG_proposta_de_telas_v4.pdf` (Telas 03 e 04) | Disponível (29 telas) | **Proposta de interface** | Define Painel do Ciclo (Tela 03) e Formulário Único Objetivo/Programa/Ação (Tela 04) com gestor da base de membros/servidores. |
| 3 | `SISPLAG_Questionario_Validacao_Cliente_v0 7...md` | Disponível (respondido) | **Decisão confirmada** | Confirma minuta aprovada (aguardando assinatura PGJ), fluxo interno sem PGA obrigatório, ordenação mais antigo → mais recente e "Em atraso" como situação calculada. |
| 4 | `MINUTA - ATO PGJ - GESTÃO ESTRATÉGICA - ... - 03_11_2026...pdf` | Disponível | **Regra prevista em minuta normativa** (não publicada) | Arts. 2º–10º definem Plano Estratégico, Mapa Estratégico, competência da SEPLAG e papel do CGE. |
| 5 | `Reunião Jonatha - Daniel - Rafael ... 2026_12_01...pdf` | Disponível | **Decisão expressamente confirmada** | Confirma cadastro prévio do Mapa antes de Projetos, competência da SEPLAG, elementos **não vinculados ao Mapa** e início pelo ciclo 2022–2029. |
| 6 | `Anotações SISPLAG.odt` (Daniel/DGEP, 18–24/11/2026) | Disponível | **Pendência funcional / Sugestão técnica** | Questiona cálculo do `% de cumprimento`/faixas (item 3.2), confirma gestão exclusiva SEPLAG (4.1), aponta falta de relatório de objetivos/programas/ações (27.2) e campo de cancelamento de ação (128). |
| 7 | `Cópia de 2 Programas Cadastrados.xlsx` e `3 Ações Cadastradas.xlsx` | Disponível (apenas cabeçalhos + `#REF!`) | **Pendência funcional** | Cabeçalhos: `Mapa \| Plano Estratégico \| Programa \| Objetivo \| QTDE DE AÇÕES` e `PE \| PROGRAMA \| AÇÃO \| OBJETIVOS \| QTDE INDICADORES`. Sem linhas de dados populadas. |
| 8 | `Transcricoes_Reuniao_SEPLAG.md` | Disponível | **Fonte histórica sujeita a validação** | Registra dor de dados dispersos (Hórus/Intranet/planilhas) e centralidade do Mapa Estratégico. |
| 9 | PGA nº `001.2026.099407` | Citado no Questionário v0.7 (item 1.2) | Contexto institucional | Referenciado como cronograma de entregas e prioridades. |

---

## 2. Regras de Negócio (`RN-MAP-*`) e Conflitos Resolvidos

- **RN-MAP-001 — Dependência prévia para Projetos:** O futuro Cadastro de Projetos (`SPEC-002`) dependerá das informações estratégicas previamente cadastradas na `SPEC-001`.  
  *Origem:* Reunião 01/12/2026 (linhas 345–350) | *Classificação:* Decisão expressamente confirmada.
- **RN-MAP-002 — Competência de Cadastro pela SEPLAG:** A SEPLAG é a unidade responsável pelo cadastro, manutenção e vinculação dos elementos estratégicos no sistema.  
  *Origem:* Reunião 01/12/2026 (linhas 417–424) + Minuta Ato PGJ art. 10 + `Anotações SISPLAG.odt` (item 4.1) | *Classificação:* Decisão expressamente confirmada.
- **RN-MAP-003 — Elementos fora do Mapa Estratégico (prevalece sobre Tela 04):** O sistema deve permitir o cadastro de Objetivos, Programas ou Ações **não vinculados** ao Mapa Estratégico vigente, mediante opção explícita de vínculo ao Mapa.  
  *Origem:* Reunião 01/12/2026 (linhas 432–441) | *Classificação:* Decisão expressamente confirmada (prevalece sobre a regra de hierarquia obrigatória descrita na Tela 04 da Proposta v4).
- **RN-MAP-004 — Referência Inicial do Ciclo 2022–2029:** O Mapa Estratégico 2022–2029 do MPPB deve ser suportado como referência inicial de ciclo de planejamento (relativamente estático até 2029, com possibilidade de revisão/inclusão eventual).  
  *Origem:* Reunião 01/12/2026 (linhas 442–448) | *Classificação:* Decisão expressamente confirmada.
- **RN-MAP-005 — Preparação para Vínculo com Propostas:** A estrutura cadastral deve expor identificadores e estado de vigência/disponibilidade que permitam a associação posterior de propostas de projetos (`SPEC-002`).  
  *Origem:* Reunião 01/12/2026 | *Classificação:* Decisão expressamente confirmada.
- **RN-MAP-006 — Seleção de Gestor da Base Corporativa:** O gestor/responsável de Objetivo, Programa ou Ação é selecionado a partir da base corporativa de membros e servidores, identificando o tipo (`promotor(a)`, `procurador(a)` ou `servidor(a)`).  
  *Origem:* Proposta v4 (Tela 04, pág. 4) | *Classificação:* Proposta de interface alinhada ao boilerplate (`ServidorAutocomplete`).
- **RN-MAP-007 — Ordenação Padrão de Listagens:** Listagens de acompanhamento seguem ordenação padrão do registro mais antigo para o mais recente (com opção de filtros por período/ciclo).  
  *Origem:* Questionário v0.7 (item 26) | *Classificação:* Decisão confirmada.
- **RN-MAP-008 — Centralização e Eliminação de Pulverização:** Os cadastros estratégicos substituem controles dispersos entre Intranet, Hórus e planilhas.  
  *Origem:* `Transcricoes_Reuniao_SEPLAG.md` | *Classificação:* Fonte histórica sujeita a validação.

---

## 3. Requisitos Funcionais (`RF-MAP-*`)

- **RF-MAP-001 — Gestão de Ciclos de Planejamento:** Permitir à SEPLAG cadastrar, consultar, editar e gerenciar ciclos de planejamento (ex.: `2022–2029`).
- **RF-MAP-002 — Gestão de Objetivos Estratégicos:** Permitir à SEPLAG cadastrar, consultar e manter objetivos estratégicos.
- **RF-MAP-003 — Gestão de Programas:** Permitir à SEPLAG cadastrar, consultar e manter programas.
- **RF-MAP-004 — Gestão de Ações:** Permitir à SEPLAG cadastrar, consultar e manter ações.
- **RF-MAP-005 — Associação entre Elementos Estratégicos:** Permitir vincular ciclos, objetivos estratégicos, programas e ações entre si, formando o desdobramento `Objetivo → Programa → Ação` do Mapa Estratégico (Tela 03).
- **RF-MAP-006 — Cadastro de Elementos Não Vinculados ao Mapa:** Permitir registrar objetivos, programas ou ações sem vínculo obrigatório com o Mapa Estratégico (`RN-MAP-003`).
- **RF-MAP-007 — Responsáveis e Gestores:** Permitir associar gestor responsável (`promotor(a)`, `procurador(a)` ou `servidor(a)`) a partir da base corporativa de membros e servidores (`RN-MAP-006`).
- **RF-MAP-008 — Painel do Ciclo e Formulário Único (Telas 03 e 04):** Disponibilizar o Painel do Ciclo (Tela 03: desdobramento `Objetivo → Programa → Ação`, filtro por período `2025`, `2026`..., gestor responsável e espaço reservado para `% de cumprimento` e faixas configuráveis) e o Formulário Único de Cadastro/Edição (Tela 04: seleção do tipo Objetivo/Programa/Ação, vínculo opcional ao Mapa/Ciclo e gestor), utilizando Vue 3, Vuetify 3, Pinia, identidade visual SEPLAG, paleta institucional, responsividade e acessibilidade.
- **RF-MAP-009 — Base para Associação Futura (`SPEC-002`):** Garantir que os elementos cadastrados possuam identificadores únicos e situação (ex.: ativo/inativo) consumíveis pelo futuro módulo de propostas de projetos.

---

## 4. Modelo Conceitual (Entidades e Cardinalidades Confirmadas vs. Pendentes)

```mermaid
erDiagram
    CICLO_PLANEJAMENTO |o--o{ OBJETIVO_ESTRATEGICO : "contem (opcional por RN-MAP-003)"
    OBJETIVO_ESTRATEGICO }o--o{ PROGRAMA : "associa (1:N ou N:N a confirmar)"
    PROGRAMA }o--o{ ACAO : "associa (1:N ou N:N a confirmar)"
    GESTOR_CORPORATIVO ||--o{ OBJETIVO_ESTRATEGICO : "gerencia"
    GESTOR_CORPORATIVO ||--o{ PROGRAMA : "gerencia"
    GESTOR_CORPORATIVO ||--o{ ACAO : "gerencia"
    PROPOSTA_PROJETO_SPEC002 }o--o{ OBJETIVO_ESTRATEGICO : "vinculo futuro (SPEC-002)"
    PROPOSTA_PROJETO_SPEC002 }o--o{ PROGRAMA : "vinculo futuro (SPEC-002)"
    PROPOSTA_PROJETO_SPEC002 }o--o{ ACAO : "vinculo futuro (SPEC-002)"
```

**Notas de Integridade do Modelo:**
- `OBJETIVO_ESTRATEGICO`, `PROGRAMA` e `ACAO` podem existir **sem vínculo** com `CICLO_PLANEJAMENTO` / Mapa Estratégico (`RN-MAP-003`).
- O cabeçalho da planilha `Cópia de 3 Ações Cadastradas.xlsx` possui coluna `OBJETIVOS` (plural), reforçando a necessidade de confirmar se `Programa ↔ Objetivo` e `Ação ↔ Programa` exigem cardinalidade `N:N` ou `1:N`.

---

## 5. Fluxos de Utilização

```mermaid
flowchart TD
    A["SEPLAG acessa Painel do Ciclo (Tela 03)"] --> B{"Ação desejada"}
    B -->|Consultar / Filtrar| C["Filtra por período (ex: 2025, 2026) e visualiza Objetivo -> Programa -> Ação"]
    B -->|Novo Ciclo| D["Cadastra Ciclo de Planejamento (ex: 2022-2029)"]
    B -->|Novo Elemento| E["Abre Formulário Único de Cadastro (Tela 04)"]
    E --> F{"Vinculado ao Mapa Estratégico?"}
    F -->|Sim| G["Seleciona Ciclo/Elemento Pai e Gestor (base corporativa)"]
    F -->|Não - RN-MAP-003| H["Marca como não vinculado ao Mapa e informa Gestor"]
    G --> I["Salva/Publica elemento no Painel do Ciclo"]
    H --> I
    B -->|Manter / Editar| J["Edita dados, associações ou gestor e salva"]
```

---

## 6. User Stories & Critérios de Aceite (`CA-MAP-*`)

### User Story 1 — Gestão de Ciclos e Elementos do Mapa Estratégico (Priority: P1)
Como operador da **SEPLAG**, quero cadastrar e manter ciclos de planejamento, objetivos estratégicos, programas, ações e suas associações para estruturar o Mapa Estratégico institucional.

**Independent Test**: Acessar o painel (Tela 03), cadastrar um ciclo (`2022–2029`), um objetivo, um programa e uma ação associados com gestor da base corporativa, e verificar a exibição na hierarquia do painel.

**Acceptance Scenarios**:
1. **CA-MAP-001**: **Given** usuário autenticado com perfil `SISPLAG — SEPLAG` no Painel do Ciclo (Tela 03), **When** cadastrar um ciclo de planejamento válido (ex.: `2022–2029`), **Then** o ciclo é persistido e fica disponível para associação de objetivos e elementos.
2. **CA-MAP-002**: **Given** ciclo de planejamento existente, **When** cadastrar objetivo estratégico, programa e ação pela Tela 04 associando-os entre si e a um gestor da base corporativa (indicando promotor/procurador/servidor), **Then** os elementos e seus vínculos são persistidos e exibidos no painel.

---

### User Story 2 — Cadastro de Elementos Não Vinculados ao Mapa Estratégico (Priority: P1)
Como operador da **SEPLAG**, quero cadastrar objetivos, programas ou ações fora do Mapa Estratégico para contemplar demandas estratégicas ou setoriais não vinculadas ao mapa vigente.

**Independent Test**: Cadastrar uma ação ou programa marcando ausência de vínculo com o Mapa Estratégico e confirmar que o sistema aceita e exibe o registro corretamente.

**Acceptance Scenarios**:
3. **CA-MAP-003**: **Given** usuário `SISPLAG — SEPLAG` no formulário de cadastro (Tela 04), **When** registrar um objetivo, programa ou ação sem vínculo ao Mapa Estratégico, **Then** o sistema permite o salvamento sem exigir ciclo/elemento pai e identifica o item como não vinculado ao mapa.

---

### User Story 3 — Consulta, Manutenção e Controle de Acesso (Priority: P2)
Como operador da **SEPLAG**, quero consultar, filtrar por período e atualizar elementos estratégicos e seus gestores, mantendo integridade para futuras propostas de projetos.

**Independent Test**: Filtrar elementos por período no painel (Tela 03), editar um registro existente e validar restrição de escrita para perfil sem permissão de manutenção.

**Acceptance Scenarios**:
4. **CA-MAP-004**: **Given** elementos cadastrados no painel, **When** o usuário `SISPLAG — SEPLAG` filtrar por período (ex.: `2025`, `2026`) ou editar atributos/associações, **Then** o painel reflete os resultados filtrados ordenados do mais antigo para o mais recente e persiste as atualizações.
5. **CA-MAP-005**: **Given** usuário com perfil `SISPLAG — Consulta`, **When** acessar o Painel do Ciclo (Tela 03), **Then** pode visualizar os elementos conforme escopo autorizado, sem ações de criação/edição/exclusão.

### Edge Cases
- Tentativa de exclusão ou cancelamento de ação/elemento já associado a outro elemento ou a futura proposta de projeto (`SPEC-002`): comportamento exato (bloqueio vs. inativação lógica — citado no item 128 de `Anotações SISPLAG.odt`) **pendente de definição**.
- Divergência entre a Tela 04 (que exigia hierarquia obrigatória e pesos de indicadores somando 100%) e a Reunião de 01/12/2026 (`RN-MAP-003`): prevalece a permissão de elementos fora do Mapa; a exigência de pesos de indicadores na SPEC-001 depende da definição da fórmula de `% de cumprimento`.

---

## 7. Matriz de Rastreabilidade

| Fonte | Regra de Negócio | Requisito Funcional | Critério de Aceite |
|---|---|---|---|
| Reunião 01/12/2026 | `RN-MAP-004` | `RF-MAP-001` | `CA-MAP-001` |
| Reunião 01/12/2026 + Proposta v4 (Telas 03/04) + Minuta art. 10 | `RN-MAP-002`, `RN-MAP-006` | `RF-MAP-002`, `RF-MAP-003`, `RF-MAP-004`, `RF-MAP-005`, `RF-MAP-007`, `RF-MAP-008` | `CA-MAP-002`, `CA-MAP-004`, `CA-MAP-005` |
| Reunião 01/12/2026 | `RN-MAP-003` | `RF-MAP-006` | `CA-MAP-003` |
| Questionário v0.7 (item 26) | `RN-MAP-007` | `RF-MAP-008` | `CA-MAP-004` |
| Reunião 01/12/2026 | `RN-MAP-001`, `RN-MAP-005` | `RF-MAP-009` | `CA-MAP-001`, `CA-MAP-002` |
| `Transcricoes_Reuniao_SEPLAG.md` | `RN-MAP-008` | `RF-MAP-001` a `RF-MAP-008` | `CA-MAP-001` a `CA-MAP-004` |

---

## 8. Clarifications (`$speckit-clarify`) — Status Pós-Análise das Fontes

### Itens Esclarecidos com as Fontes Recebidas
- **Fontes disponibilizadas:** 8 novos arquivos adicionados em `docs/descoberta/`.
- **Origem dos Gestores/Responsáveis:** Confirmada pela Tela 04 da Proposta v4 — base corporativa de membros e servidores com tipo (`promotor(a)`, `procurador(a)`, `servidor(a)`), compatível com `ServidorAutocomplete`.
- **Conflito Tela 04 vs. Reunião 01/12/2026:** Resolvido em favor de `RN-MAP-003` (elementos podem ser cadastrados sem vínculo ao Mapa Estratégico).

### Pendências Restantes (antes de `$speckit-plan`)
1. **Cardinalidade exata (`1:N` vs. `N:N`):** Confirmar se um Programa pode pertencer a mais de um Objetivo e se uma Ação pode pertencer a mais de um Programa/Objetivo (como sugere a coluna `OBJETIVOS` no plural em `Cópia de 3 Ações Cadastradas.xlsx`), além da regra para múltiplos gestores.
2. **Fórmula de `% de cumprimento`, pesos de indicadores e cancelamento:** Definir se o cadastro inicial na `SPEC-001` já exige indicadores/pesos somando 100% (Tela 04) ou se o cálculo fica para incremento posterior (conforme dúvida registrada em `Anotações SISPLAG.odt` item 3.2), e definir regra de cancelamento/inativação lógica (item 128).
3. **Dados reais e perfil `SISPLAG — Gestor`:** Disponibilizar versões populadas das planilhas de Programas/Ações (as atuais têm apenas cabeçalho e `#REF!`) e confirmar se o perfil `SISPLAG — Gestor` possui apenas consulta na `SPEC-001`.
