# Plan #44716 — Inscrição de Usuário Externo com UF e Público-Alvo (Backend)

1. **Banco de Dados (`src/main/resources/sql/2026-11-30_inscricao_externo_uf_publico_alvo.sql`)**:
   - `ALTER TABLE curso.inscricao` adicionando `id_estado` e `id_publicoalvo` com `IF NOT EXISTS` e FKs para `public.estado(id)` e `curso.publicoalvo(id)`.
2. **Camada Lookup**:
   - Criar `EstadoDto` (`id`, `nome`, `sigla`) e `EstadoRepository` (`findAllByOrderBySiglaAsc`).
   - Adicionar `findAllEstados()` e `findAllPublicoAlvoExterno()`/`findAllPublicoAlvo()` em `LookupService`.
3. **Domínio Inscrição e Participante**:
   - Atualizar `Inscricao` com `@ManyToOne Estado estado` e `@ManyToOne PublicoAlvo publicoAlvo`.
   - Atualizar `InscricaoPublicaDto` com `idEstado` e `idPublicoAlvo` (`@NotNull`).
   - Atualizar `InscricaoDto` com `EstadoDto estado` e `PublicoAlvoDto publicoAlvo` e mapear em `InscricaoConverter`.
   - Atualizar `InscricaoService.realizarInscricaoPublica` para validar e associar `Estado` e `PublicoAlvo`.
4. **Endpoints Públicos (`PublicController`)**:
   - `GET /public/estados`
   - `GET /public/publicos-alvo`
5. **Testes**:
   - Criar `InscricaoServicePublicaUfPublicoAlvoTest` validando persistência e erros quando UF ou Público-Alvo são omitidos/inexistentes.

