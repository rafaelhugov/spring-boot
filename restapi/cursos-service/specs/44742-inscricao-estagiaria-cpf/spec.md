# Spec: GLPI #44742 — Inscrição de Estagiário como Público Interno e Mensagem da Aba

## Contexto
Chamado GLPI #44742: estagiária (CPF `116.219.274-74`, matrícula ativa em `public.servidor` com `tipocargo.tipo = 'S'`, cargo `ESTAGIÁRIO VOLUNTÁRIO` e login ativo em `autorizacao.usuarioservidor_vw`) informou o CPF na aba de inscrição externa e recebeu a mensagem desatualizada:
`"Este CPF pertence a um membro ou servidor. Por favor, utilize a aba 'Membros e Servidores'."`

## Requisitos
1. **Tratamento como Público Interno condicionado ao login institucional:**
   - Na verificação/reutilização de CPF pelo fluxo de inscrição externa (`InscricaoService.verificarParticipanteParaInscricao` e `ParticipanteService.reutilizarParticipanteExternoExistente`), considerar o participante como bloqueado para o fluxo externo apenas quando possuir vínculo ativo em `public.servidor` **e** login institucional ativo em `autorizacao.usuarioservidor_vw`.
   - Caso um vínculo em `public.servidor` não possua login institucional em `autorizacao.usuarioservidor_vw`, não bloquear sua inscrição pelo fluxo externo.
2. **Atualização da mensagem de erro:**
   - Substituir a referência obsoleta `"aba 'Membros e Servidores'"` por `"aba 'Público Interno'"`, contemplando também estagiários:
     `"Este CPF pertence a um membro, servidor ou estagiário com acesso institucional. Por favor, utilize a aba 'Público Interno'."`
3. **Suporte a público-alvo Estagiários na validação interna:**
   - Garantir que `InscricaoService.servidorAtendePublicoAlvoInterno` aceite também públicos-alvo contendo `ESTAGIAR` quando o cargo/tipoCargo do servidor corresponder a estagiário.

