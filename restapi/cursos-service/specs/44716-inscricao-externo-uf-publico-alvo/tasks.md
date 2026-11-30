# Tasks #44716 — Inscrição de Usuário Externo com UF e Público-Alvo (Backend)

- [x] T001 Criar script SQL `2026-11-30_inscricao_externo_uf_publico_alvo.sql` em `src/main/resources/sql/`
- [x] T002 Criar `EstadoDto` e `EstadoRepository` e atualizar `LookupService`
- [x] T003 Atualizar `Inscricao`, `InscricaoPublicaDto`, `InscricaoDto` e `InscricaoConverter`
- [x] T004 Atualizar `InscricaoService.realizarInscricaoPublica` para validar e persistir `estado` e `publicoAlvo`
- [x] T005 Adicionar `GET /public/estados` e `GET /public/publicos-alvo` em `PublicController`
- [x] T006 Criar e executar testes unitários em `cursos-service`
