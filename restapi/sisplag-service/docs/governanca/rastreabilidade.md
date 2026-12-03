# Rastreabilidade GLPI, Spec Kit e GitLab — SISPLAG

## 1. Padrão Institucional Obrigatório (Regra P0)

Todas as branches, especificações, commits e Merge Requests do SISPLAG seguem a convenção institucional dos monorepositórios `mppb-vue`, `spring-boot` e `memoria-mppb`.

| Artefato | Convenção Obrigatória | Exemplo (Chamado Principal #44800) |
| :--- | :--- | :--- |
| **Branch (Feature/Melhoria)** | `feature/glpi#<numero>-<slug>` | `feature/glpi#44800-inicializacao-sisplag` |
| **Branch (Hotfix)** | `hotfix/glpi#<numero>-<slug>` | `hotfix/glpi#44800-ajuste-autenticacao` |
| **Pasta Spec Kit (Frontend)** | `mppb-vue/sisplag-web/specs/<numero>-<slug>/` | `mppb-vue/sisplag-web/specs/44800-mapa-estrategico/` |
| **Pasta Spec Kit (Backend)** | `spring-boot/restapi/sisplag-service/specs/<numero>-<slug>/` | `spring-boot/restapi/sisplag-service/specs/44800-mapa-estrategico/` |
| **Commit** | `<tipo>(<escopo>): GLPI #<numero> - <resumo curto>` + parágrafo funcional | `docs(sisplag): GLPI #44800 - definir governanca de agentes` |
| **Merge Request (GitLab)** | `GLPI #<numero> — <Resumo funcional da entrega>` | `GLPI #44800 — Inicialização e governança do SISPLAG` |

> **Nota de compatibilidade:** Padrões alternativos como `tarefa/glpi-...` não devem ser usados nos monorepositórios do MPPB, pois violam a regra P0 vigente (`feature/glpi#...` ou `hotfix/glpi#...`).

## 2. Regra Multi-Repositório
Quando uma demanda envolver Frontend (`mppb-vue/sisplag-web`) e Backend (`spring-boot/restapi/sisplag-service`), ambos os monorepositórios devem utilizar **exatamente o mesmo nome de branch** `(feature|hotfix)/glpi#<numero>-<slug>`. Se houver atualização de memória técnica (`memoria-mppb`), usar também o mesmo nome de branch.

## 3. Política Git e Proteção de Branch Principal
- **Commits:** autorizados dentro de demandas GLPI aprovadas, restritos aos arquivos da demanda (proibido incluir alterações de outros projetos).
- **Push:** autorizado exclusivamente para a branch P0 da demanda (`feature/glpi#<numero>-<slug>` ou `hotfix/glpi#<numero>-<slug>`).
- **Merge Request:** criação autorizada no GitLab após validações técnicas e revisão.
- **Merge e Produção:** merge somente com **aprovação humana** segundo as políticas do GitLab institucional; proibida publicação automática em produção.
- **Branch `master`:** nunca desenvolver, fazer commit ou merge direto na `master`.
- **Proxy GitLab interno (`http://10.94.0.83:8132`):** em ambientes de agentes com `http_proxy`/`https_proxy`, usar `git -c http.proxy=` ou configurar `git config --global http.http://10.94.0.83:8132.proxy ""`.
