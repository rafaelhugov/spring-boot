package br.gov.mppb.sisplag.feature.exemplo;

import br.gov.mppb.sisplag.feature.exemplo.converter.ExemploConverter;
import br.gov.mppb.sisplag.feature.exemplo.dto.ExemploDto;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT, properties = {
    "spring.datasource.url=jdbc:h2:mem:exemplo_ctrl_test;DB_CLOSE_DELAY=-1;INIT=CREATE SCHEMA IF NOT EXISTS administrador\\\\;CREATE SCHEMA IF NOT EXISTS autorizacao"
})
@AutoConfigureMockMvc
@ActiveProfiles({"dev", "insecure"})
public class ExemploControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExemploService service;

    @MockBean
    private ExemploConverter converter;

    @Test
    @WithMockUser
    void deveListarExemplosComSucesso() throws Exception {
        Exemplo exemplo = new Exemplo();
        exemplo.setId(1L);
        exemplo.setNome("Exemplo Teste");

        ExemploDto dto = new ExemploDto();
        dto.setId(1L);
        dto.setNome("Exemplo Teste");

        Mockito.when(service.findAll(Mockito.nullable(String.class), Mockito.any(Pageable.class)))
               .thenReturn(new PageImpl<>(Collections.singletonList(exemplo)));
               
        Mockito.when(converter.toDto(Mockito.any(Exemplo.class)))
               .thenReturn(dto);

        mockMvc.perform(get("/exemplos")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].nome").value("Exemplo Teste"))
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    @WithMockUser
    void deveRetornar404AoDeletarExemploInexistente() throws Exception {
        Mockito.when(service.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(delete("/exemplos/999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    void deveRetornar400AoOrdenarPorCampoInvalido() throws Exception {
        Mockito.when(service.findAll(Mockito.nullable(String.class), Mockito.any(Pageable.class)))
               .thenThrow(new org.springframework.data.mapping.PropertyReferenceException(
                   "campoInvalido", 
                   org.springframework.data.util.TypeInformation.of(Exemplo.class), 
                   Collections.emptyList()
               ));

        mockMvc.perform(get("/exemplos?sort=campoInvalido")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Parâmetro de ordenação inválido"))
                .andExpect(jsonPath("$.detail").value("A propriedade 'campoInvalido' não existe no tipo 'Exemplo'."));
    }
}
