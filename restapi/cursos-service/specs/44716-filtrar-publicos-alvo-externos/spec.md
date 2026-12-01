# GLPI #44716 — Públicos-alvo na inscrição externa

O detalhe público do curso deve disponibilizar os públicos-alvo externos vinculados ao curso, identificados pelo tipo E. A lista contém os identificadores e nomes usados pelo formulário de inscrição.

- Um curso com OAB, Defensoria Pública, Membros do Judiciário e públicos internos deve oferecer apenas os três públicos externos na inscrição externa.
- Público Externo Geral fica disponível quando estiver vinculado ao curso.
- Para cursos sem públicos externos, a lista vai vazia e a inscrição externa fica indisponível.
- A inscrição externa exige um identificador presente na lista do curso. A API rejeita públicos internos e públicos de outros cursos antes de cadastrar ou atualizar o participante.
