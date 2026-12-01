# Plan: Filtro e Exibição de Público-Alvo na Lista de Participantes (GLPI #44771)

1. Adicionar `publicoAlvoLabel` em `InscricaoDto`.
2. Criar método de resolução de categoria interna (`Membro`, `Servidor`, `Estagiário`, `Assessor`) e correspondência com `PublicoAlvo` em `InscricaoService` (reutilizando a lógica de normalização existente).
3. Atualizar `InscricaoService.toDto` para preencher `publicoAlvoLabel` para internos e externos.
4. Atualizar `InscricaoRepository` e `InscricaoService.findAllByCursoId` / `exportarParaExcel` para suportar filtro opcional `publicoAlvoId` (preservando paginação e ordenação).
5. Atualizar `CursoController` (`findAll` e `exportarParaExcel`) para receber `publicoAlvoId`.
6. Atualizar `InscricaoExcelExporter` para incluir a coluna `Público-Alvo`.
7. Criar/atualizar testes unitários cobrindo resolução de label interno/externo, filtro por público-alvo interno/externo e exportação Excel.

