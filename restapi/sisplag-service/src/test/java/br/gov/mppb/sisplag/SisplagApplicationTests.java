package br.gov.mppb.sisplag;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:boiler_app_test;DB_CLOSE_DELAY=-1;INIT=CREATE SCHEMA IF NOT EXISTS administrador\\\\;CREATE SCHEMA IF NOT EXISTS autorizacao"
})
@ActiveProfiles({"dev", "insecure"})
class SisplagApplicationTests {

    @Test
    void contextLoads() {
    }

}
