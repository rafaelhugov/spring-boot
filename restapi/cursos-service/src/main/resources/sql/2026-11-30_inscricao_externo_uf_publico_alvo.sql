ALTER TABLE curso.participante
    ADD COLUMN IF NOT EXISTS id_estado INTEGER REFERENCES public.estado(id);

ALTER TABLE curso.inscricao
    ADD COLUMN IF NOT EXISTS id_publicoalvo INTEGER REFERENCES curso.publicoalvo(id);
