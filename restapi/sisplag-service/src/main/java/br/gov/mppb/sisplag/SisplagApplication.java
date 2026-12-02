package br.gov.mppb.sisplag;

import mppb.restapi.common.feature.configuracao.config.MailConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(
        basePackages = {"mppb.restapi.common", "br.gov.mppb.sisplag"},
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = MailConfig.class
        )
)
@EntityScan(basePackages = {"mppb.restapi.common", "br.gov.mppb.sisplag"})
@EnableJpaRepositories(basePackages = {"mppb.restapi.common", "br.gov.mppb.sisplag"})
@EnableFeignClients
public class SisplagApplication {

    public static void main(String[] args) {
        SpringApplication.run(SisplagApplication.class, args);
    }

}
