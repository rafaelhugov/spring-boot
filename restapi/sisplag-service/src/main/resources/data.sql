-- ============================================================
-- Configurações mínimas para inicialização (restapi-common)
-- ============================================================
INSERT INTO administrador.configuracao (id, propriedade, valor)
VALUES (1, 'global.instituicao.ip_email', 'localhost');

INSERT INTO administrador.configuracao (id, propriedade, valor)
VALUES (2, 'global.instituicao.porta_email', '25');

-- ============================================================
-- Dados de exemplo para o feature de Exemplo (H2 dev)
-- ============================================================
INSERT INTO exemplo (nome, descricao, ativo) VALUES ('Exemplo de Teste 1', 'Descrição do primeiro exemplo vindo do banco H2', true);
INSERT INTO exemplo (nome, descricao, ativo) VALUES ('Exemplo de Teste 2', 'Descrição do segundo exemplo para validar a listagem', true);
INSERT INTO exemplo (nome, descricao, ativo) VALUES ('Exemplo de Teste 3', 'Terceiro registro para testar a paginação futura', false);
