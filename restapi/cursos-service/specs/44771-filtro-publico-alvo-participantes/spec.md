# Spec: Filtro e Exibição de Público-Alvo na Lista de Participantes (GLPI #44771)

## Contexto
Chamado GLPI #44771: Adicionar o filtro por público-alvo na lista de participantes do curso e exibir o label de público-alvo na listagem de cada participante (tanto interno quanto externo), incluindo exportação Excel.

## Requisitos Funcionais
1. **Exibição (`publicoAlvoLabel` no `InscricaoDto`):**
   - Participante **externo**: retornar o nome do público-alvo selecionado na inscrição (`Inscricao.publicoAlvo.nome`).
   - Participante **interno** (inclusive inscrições legadas sem `publicoAlvo` persistido): derivar a partir dos dados do RH (`ServidorProjection.tipoCargoNome` / `cargoNome`) e retornar rótulos curtos:
     - `Estagiário`
     - `Assessor`
     - `Membro`
     - `Servidor`
   - Ao realizar novas inscrições internas, persistir também a referência de `PublicoAlvo` compatível quando disponível no curso.
2. **Filtro (`publicoAlvoId`) nos endpoints de listagem e exportação:**
   - `GET /api/cursos/{cursoId}/participantes` deve aceitar `@RequestParam(required = false) Long publicoAlvoId`.
   - `GET /api/cursos/{cursoId}/participantes/export` deve aceitar `@RequestParam(required = false) Long publicoAlvoId`.
   - O filtro deve funcionar tanto para públicos-alvo externos (`Inscricao.publicoAlvo.id`) quanto para públicos-alvo internos (considerando `Inscricao.publicoAlvo.id` ou correspondência via RH para inscrições internas existentes).
3. **Exportação Excel (`InscricaoExcelExporter`):**
   - Incluir coluna `Público-Alvo` preenchida com `publicoAlvoLabel`.

