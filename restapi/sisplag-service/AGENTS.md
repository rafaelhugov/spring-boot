# AGENTS.md — SISPLAG Backend (`sisplag-service`)

> Instruções locais para agentes de IA (**Codex**, **Claude Code** e **Gemini**) atuando no backend do **SISPLAG — Sistema de Planejamento e Gestão da SEPLAG/MPPB**.

## 1. Hierarquia de Regras
1. **Regras Globais P0 (Workspace):** [`/home/rafaelhugo/projetosMPPB/AGENTS.md`](file:///home/rafaelhugo/projetosMPPB/AGENTS.md) e [`../../.specify/memory/constitution.md`](file:///home/rafaelhugo/projetosMPPB/spring-boot/.specify/memory/constitution.md).
2. **Governança SISPLAG (este serviço):**
   - [Fluxo de Desenvolvimento](docs/governanca/fluxo-desenvolvimento.md)
   - [Contrato de Demanda (Template)](docs/governanca/contrato-demanda.template.yaml)
   - [Papéis dos Agentes](docs/governanca/papeis-agentes.md)
   - [Rastreabilidade GLPI e GitLab](docs/governanca/rastreabilidade.md)
   - [Referências Funcionais](docs/governanca/referencias-funcionais.md)

## 2. Política Obrigatória do GLPI
- **REGRA-GLPI-001 (Origem):** Toda alteração (código, funcionalidade, correção, melhoria, refatoração ou configuração) exige vínculo com um chamado GLPI válido. Chamado principal do projeto: **GLPI #44800** (`https://suporteditec.mppb.mp.br/front/ticket.form.php?id=44800`).
- **REGRA-GLPI-002 (Autorização):** Proibido iniciar implementação sem identificar o chamado e confirmar autorização explícita. Sem acesso ao GLPI, a autorização deve ser informada por responsável humano, mantendo `status: nao_verificado`. Número de chamado **não** equivale a autorização automática.
- **REGRA-GLPI-003 (Escopo):** Atuar estritamente no escopo autorizado no contrato da demanda.
- **REGRA-GLPI-004 (Rastreabilidade):** Especificação, branch, commits, Merge Request e evidências de teste devem referenciar o chamado GLPI.
- **REGRA-GLPI-005 (Encerramento):** Agentes não encerram chamados GLPI; o encerramento depende de verificação técnica, integração e homologação institucional.

## 3. Padrões Técnicos e Spec Kit
- **Stack:** Java 21, Spring Boot 3.4.4, `mppb.microservices:restapi-common:1.0.0`, Spring Security, Spring Data JPA (H2 em dev / Oracle-PostgreSQL em prod conforme ambiente), SpringDoc OpenAPI 3. Pacote Java planejado: `br.gov.mppb.sisplag`.
- **Arquitetura em Camadas:** `Controller` (rotas, validação `@Valid`, OpenAPI) → `Service` (regras de negócio, uso de `restapi-common`) → `Repository` (Spring Data JPA). Nunca expor `@Entity` diretamente; usar DTOs e `EntityConverterImpl`.
- **Autoridade de Contrato OpenAPI:** Este backend é a fonte da verdade dos contratos de API. Gerar/atualizar `specs/<numero-glpi>-<slug>/contracts/openapi.yaml` para consumo pelo frontend (`mppb-vue/sisplag-web`).
- **Isolamento Spec Kit:** Especificações residem exclusivamente em `restapi/sisplag-service/specs/<numero-glpi>-<slug>/`. Antes de iniciar uma demanda, atualize `spring-boot/.specify/feature.json` para apontar para `restapi/sisplag-service/specs/<numero-glpi>-<slug>`.

## 4. Política Git e Restrições Operacionais
- **Commits:** autorizados dentro de demandas GLPI aprovadas, contendo exclusivamente arquivos da demanda.
- **Push:** autorizado exclusivamente para a branch P0 da demanda (`feature/glpi#<numero>-<slug>` ou `hotfix/glpi#<numero>-<slug>`).
- **Merge Request:** criação autorizada após validações técnicas e revisão independente.
- **Merge e Produção:** merge permitido **somente com aprovação humana** no GitLab institucional; proibida publicação automática em produção.
- **Proteções:** nunca desenvolver diretamente na `master`, nunca incluir alterações de outros serviços do `spring-boot/restapi` (`cursos-service`, `fundo-service`, `mobile-service`, `athena-service`, `ceap-service`, `eleicao-service`) e nunca atuar fora do escopo do chamado.

