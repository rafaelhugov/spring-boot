package br.gov.mppb.sisplag.feature.exemplo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:exemplo_srv_test;DB_CLOSE_DELAY=-1;INIT=CREATE SCHEMA IF NOT EXISTS administrador\\\\;CREATE SCHEMA IF NOT EXISTS autorizacao"
})
@ActiveProfiles({"dev", "insecure"})
@Transactional
public class ExemploServiceTest {

    @Autowired
    private ExemploService service;

    @Autowired
    private ExemploRepository repository;

    @Test
    void deveSalvarNovoExemploComSucesso() {
        Exemplo exemplo = new Exemplo();
        exemplo.setNome("Novo Exemplo de Teste");
        exemplo.setDescricao("Descrição do Teste");
        exemplo.setAtivo(true);

        Exemplo salvo = service.save(exemplo);

        assertThat(salvo.getId()).isNotNull();
        assertThat(salvo.getNome()).isEqualTo("Novo Exemplo de Teste");
    }

    @Test
    void deveBuscarExemplosPaginadosComFiltro() {
        Exemplo exemplo = new Exemplo();
        exemplo.setNome("BuscaEspecifica");
        exemplo.setAtivo(true);
        repository.save(exemplo);

        Page<Exemplo> resultado = service.findAll("BuscaEspecifica", PageRequest.of(0, 10));

        assertThat(resultado.getContent()).hasSize(1);
        assertThat(resultado.getContent().get(0).getNome()).isEqualTo("BuscaEspecifica");
    }
}
