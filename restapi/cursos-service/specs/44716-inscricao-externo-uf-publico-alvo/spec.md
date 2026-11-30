# Spec #44716 — Inscrição de Usuário Externo com UF e Público-Alvo (Backend)

- **GLPI:** https://suporteditec.mppb.mp.br/front/ticket.form.php?id=44716
- **Branch:** `feature/glpi#44716-inscricao-externo-uf-publico-alvo`
- **Serviço:** `cursos-service`

## 1. Contexto e Objetivo
Permitir que, na inscrição pública de usuário externo (`POST /public/inscricoes/{hash}/externo`), sejam informados e persistidos:
1. A **UF** da pessoa (`id_estado` → `public.estado`) no cadastro do `Participante` (`curso.participante`), atualizável na re-inscrição;
2. O **Público-Alvo** a que ela pertence (`id_publicoalvo` → `curso.publicoalvo`) na `Inscricao` (`curso.inscricao`), utilizando a mesma fonte de dados do cadastro de curso.

## 2. Requisitos Funcionais
- **RF01:** Adicionar coluna `id_estado` (FK `public.estado`) em `curso.participante` e `id_publicoalvo` (FK `curso.publicoalvo`) em `curso.inscricao` via script SQL idempotente.
- **RF02:** Expor endpoints públicos em `PublicController`:
  - `GET /public/estados` — lista todas as UFs ordenadas por sigla.
  - `GET /public/publicos-alvo` — lista os públicos-alvo disponíveis (reutilizando `LookupService` e `PublicoAlvoDto`).
- **RF03:** Atualizar `InscricaoPublicaDto` com `idEstado` e `idPublicoAlvo` obrigatórios para inscrição externa.
- **RF04:** Em `InscricaoService.realizarInscricaoPublica`, validar a existência de `Estado` e `PublicoAlvo` informados (lançando `BusinessRuleException` se ausentes ou inválidos) e persistir ambos na `Inscricao`.
- **RF05:** Expor `estado` (`EstadoDto`) e `publicoAlvo` (`PublicoAlvoDto`) em `InscricaoDto` / `InscricaoConverter`.

## 3. Critérios de Aceite
- Inscrição pública externa sem `idEstado` ou `idPublicoAlvo` retorna erro de validação/regra de negócio (HTTP 400).
- Inscrição pública externa válida persiste `id_estado` e `id_publicoalvo` em `curso.inscricao` e retorna os respectivos objetos no `InscricaoDto`.
- Endpoints `GET /public/estados` e `GET /public/publicos-alvo` respondem sem exigir autenticação.
- Testes unitários de `InscricaoService` cobrindo sucesso e falhas de validação passam.

