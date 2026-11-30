# Plan: GLPI #44742 — Backend (`cursos-service`)

1. **Repository (`ServidorRepository`):**
   - Adicionar query nativa `possuiLoginInstitucionalAtivoPorCpf(String cpf)` verificando `public.servidor` ativo e não excluído com `EXISTS` / `JOIN` em `autorizacao.usuarioservidor_vw` (`v.login IS NOT NULL AND TRIM(v.login) <> ''`).
2. **Service (`ServidorService`):**
   - Expor `possuiLoginInstitucionalAtivoPorCpf(String cpf)`.
3. **Inscrição e Participante (`InscricaoService`, `ParticipanteService`):**
   - Substituir a checagem de bloqueio externo por `servidorService.possuiLoginInstitucionalAtivoPorCpf(cpf)`.
   - Atualizar a mensagem da `BusinessRuleException` para referenciar `"aba 'Público Interno'"` incluindo estagiários.
   - Adicionar suporte a `ESTAGIAR` em `InscricaoService.servidorAtendePublicoAlvoInterno`.
4. **Testes:**
   - Adicionar testes unitários cobrindo:
     - Bloqueio na verificação externa quando há vínculo ativo + login institucional (com a nova mensagem).
     - Liberação na verificação externa quando há vínculo ativo em `public.servidor`, porém sem login institucional.
     - Atendimento de público-alvo interno para estagiário.

