package mppb.restapi.cursos.feature.curso.service;

import mppb.restapi.cursos.feature.curso.dto.CursoPublicoDto;
import mppb.restapi.cursos.feature.curso.entity.Curso;
import mppb.restapi.cursos.feature.curso.repository.CursoRepository;
import mppb.restapi.cursos.feature.lookup.dto.PublicoAlvoDto;
import mppb.restapi.cursos.feature.lookup.entities.PublicoAlvo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CursoServicePublicosAlvoExternosTest {

    @Mock
    private CursoRepository cursoRepository;

    @InjectMocks
    private CursoService cursoService;

    @Test
    void deveExporSomentePublicosExternosVinculadosAoCurso() {
        CursoPublicoDto dto = buscarCursoPublico(Set.of(
                publico(1L, "OAB", "E"),
                publico(2L, "Defensoria Pública", "E"),
                publico(3L, "Membros do Judiciário", "e"),
                publico(4L, "Servidores do MPPB", "I")));

        assertEquals(List.of(2L, 3L, 1L),
                dto.getPublicosAlvoExternos().stream().map(PublicoAlvoDto::getId).toList());
        assertTrue(dto.isAceitaInscricaoInterna());
        assertTrue(dto.isAceitaInscricaoExterna());
    }

    @Test
    void deveExporPublicoExternoGeralQuandoVinculadoAoCurso() {
        CursoPublicoDto dto = buscarCursoPublico(Set.of(publico(5L, "Público Externo Geral", "E")));

        assertEquals(List.of("Público Externo Geral"),
                dto.getPublicosAlvoExternos().stream().map(PublicoAlvoDto::getNome).toList());
        assertTrue(dto.isAceitaInscricaoExterna());
    }

    @Test
    void deveIndicarQueCursoComApenasPublicoInternoNaoAceitaInscricaoExterna() {
        CursoPublicoDto dto = buscarCursoPublico(Set.of(publico(4L, "Servidores do MPPB", "I")));

        assertTrue(dto.getPublicosAlvoExternos().isEmpty());
        assertFalse(dto.isAceitaInscricaoExterna());
    }

    private CursoPublicoDto buscarCursoPublico(Set<PublicoAlvo> publicosAlvo) {
        UUID hash = UUID.randomUUID();
        Curso curso = Curso.builder().hashInscricao(hash).publicosAlvo(publicosAlvo).build();
        when(cursoRepository.findByHashInscricao(hash)).thenReturn(Optional.of(curso));

        return cursoService.findByHashInscricao(hash);
    }

    private PublicoAlvo publico(Long id, String nome, String tipo) {
        PublicoAlvo publico = new PublicoAlvo(nome, tipo);
        publico.setId(id);
        return publico;
    }
}
