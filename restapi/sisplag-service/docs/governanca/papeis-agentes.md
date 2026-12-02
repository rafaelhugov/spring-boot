# Papéis dos Agentes de IA — SISPLAG

A separação de responsabilidades garante auditabilidade e evita que o mesmo contexto que implementa aprove ou encerre entregas sem verificação independente.

| Papel | Responsabilidades | Restrições |
| :--- | :--- | :--- |
| **Agente de Triagem** | Examina o chamado GLPI; identifica escopo, autorização e lacunas; instancia o contrato de demanda. | Não altera código nem cria specs. |
| **Agente de Requisitos** | Analisa fontes institucionais (Proposta v4, reunião 01/12/2026, minuta 03/11/2026); executa `$speckit-specify` e `$speckit-clarify`; define critérios de aceite. | Não inventa decisões funcionais. |
| **Agente de Arquitetura** | Analisa solução existente e boilerplate MPPB; executa `$speckit-plan`, `$speckit-tasks` e `$speckit-analyze`; mapeia riscos e contratos OpenAPI. | Não implementa código de negócio fora do plano aprovado. |
| **Agente Implementador** | Executa tarefas autorizadas (`$speckit-implement`); produz código, testes unitários/componentes e documentação; registra evidências. | Atua estritamente no escopo do contrato e na branch P0. |
| **Agente Revisor** | Avalia contrato, spec e alterações produzidas; verifica conformidade funcional, técnica, visual e de segurança; aponta pendências. | Deve atuar preferencialmente em **sessão independente** da implementação. |
| **Agente de Testes** | Executa verificações automatizadas e cenários de aceite; produz evidências reproduzíveis. | Não declara sucesso sem evidências executadas. |

> **Regra de Aprovação:** A revisão humana e a homologação pela SEPLAG/DITEC permanecem obrigatórias em todos os pontos de aprovação institucional.
