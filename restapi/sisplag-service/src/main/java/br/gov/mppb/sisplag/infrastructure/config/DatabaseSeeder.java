package br.gov.mppb.sisplag.infrastructure.config;

import br.gov.mppb.sisplag.feature.exemplo.Exemplo;
import br.gov.mppb.sisplag.feature.exemplo.ExemploRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Slf4j
@Configuration
@Profile("dev")
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final ExemploRepository exemploRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Iniciando semeadura de dados de desenvolvimento (DatabaseSeeder)...");
        
        if (exemploRepository.count() == 0) {
            log.info("Inserindo dados de exemplo no banco H2...");
            
            Exemplo e1 = new Exemplo();
            e1.setNome("Exemplo de Teste 1");
            e1.setDescricao("Descrição do primeiro exemplo vindo do banco H2");
            e1.setAtivo(true);
            exemploRepository.save(e1);

            Exemplo e2 = new Exemplo();
            e2.setNome("Exemplo de Teste 2");
            e2.setDescricao("Descrição do segundo exemplo para validar a listagem");
            e2.setAtivo(true);
            exemploRepository.save(e2);

            Exemplo e3 = new Exemplo();
            e3.setNome("Exemplo de Teste 3");
            e3.setDescricao("Terceiro registro para testar a paginação futura");
            e3.setAtivo(false);
            exemploRepository.save(e3);

            log.info("Semeadura de dados de desenvolvimento concluída com sucesso! 3 registros criados.");
        } else {
            log.info("Tabela de exemplos já possui dados. Pulando semeadura.");
        }
    }
}
