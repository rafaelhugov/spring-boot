# Perfis Institucionais Propostos — SISPLAG

> **Status:** Proposta documental vinculada ao **GLPI #44800**. Estes perfis **ainda não foram cadastrados** no sistema corporativo de autorizações do MPPB (`VITE_AUTH_SIGLA_SISTEMA=SISPLAG` / `sistema.sigla: SISPLAG`) e nenhuma permissão automática deve ser presumida no código até confirmação da DITEC/SEPLAG.

## 1. Catálogo Inicial de Perfis

| Perfil | Descrição / Papel Funcional Previsto |
| :--- | :--- |
| **SISPLAG — Administrador** | Administração técnica e paramétrica do sistema, gestão de ciclos e suporte operacional. |
| **SISPLAG — SEPLAG** | Gestão do Mapa Estratégico (ciclos, objetivos, programas, ações, relacionamentos) e acompanhamento institucional. |
| **SISPLAG — Proponente** | Elaboração, salvamento em rascunho e submissão de propostas de projetos vinculadas aos elementos estratégicos. |
| **SISPLAG — Gestor** | Análise, priorização e condução da tramitação de propostas e projetos sob sua responsabilidade. |
| **SISPLAG — Executor** | Execução e atualização do andamento de projetos e ações aprovadas. |
| **SISPLAG — Consulta** | Acesso somente leitura para acompanhamento e transparência conforme escopo autorizado. |

## 2. Próximas Etapas de Autorização
1. Cadastrar a sigla oficial `SISPLAG` e os 6 perfis no portal corporativo de autorizações do MPPB.
2. Elaborar a **matriz de autorização por funcionalidade**, detalhando permissões por rota/endpoint e regras contextuais por projeto e usuário.
3. Validar a matriz junto à SEPLAG e à DITEC antes de implementar restrições `@PreAuthorize` no `sisplag-service` e guards no `sisplag-web`.

