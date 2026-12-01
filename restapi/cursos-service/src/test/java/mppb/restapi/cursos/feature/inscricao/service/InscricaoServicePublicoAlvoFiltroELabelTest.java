package mppb.restapi.cursos.feature.inscricao.service;

import jakarta.persistence.EntityManager;
import mppb.restapi.cursos.feature.common.projection.ServidorProjection;
import mppb.restapi.cursos.feature.common.service.EmailService;
import mppb.restapi.cursos.feature.common.service.ServidorService;
import mppb.restapi.cursos.feature.curso.entity.Curso;
import mppb.restapi.cursos.feature.curso.repository.CursoRepository;
import mppb.restapi.cursos.feature.curso.service.CursoService;
import mppb.restapi.cursos.feature.frequencia.service.FrequenciaService;
import mppb.restapi.cursos.feature.inscricao.converter.InscricaoConverter;
import mppb.restapi.cursos.feature.inscricao.dto.InscricaoDto;
import mppb.restapi.cursos.feature.inscricao.entity.Inscricao;
import mppb.restapi.cursos.feature.inscricao.repository.InscricaoConfirmacaoTokenRepository;
import mppb.restapi.cursos.feature.inscricao.repository.InscricaoRepository;
import mppb.restapi.cursos.feature.inscricao.util.InscricaoExcelExporter;
import mppb.restapi.cursos.feature.lookup.entities.PublicoAlvo;
import mppb.restapi.cursos.feature.participante.dto.ParticipanteDto;
import mppb.restapi.cursos.feature.participante.entity.Participante;
import mppb.restapi.cursos.feature.participante.enums.TipoParticipanteEnum;
import mppb.restapi.cursos.feature.participante.repository.ParticipanteRepository;
import mppb.restapi.cursos.feature.participante.service.ParticipanteService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InscricaoServicePublicoAlvoFiltroELabelTest {

    @Mock
    private EntityManager entityManager;
    @Mock
    private InscricaoRepository inscricaoRepository;
    @Mock
    private CursoRepository cursoRepository;
    @Mock
    private ParticipanteService participanteService;
    @Mock
    private InscricaoConverter inscricaoConverter;
    @Mock
    private InscricaoConfirmacaoTokenRepository tokenRepository;
    @Mock
    private CursoService cursoService;
    @Mock
    private ServidorService servidorService;
    @Mock
    private ParticipanteRepository participanteRepository;
    @Mock
    private EmailService emailService;
    @Mock
    private FrequenciaService frequenciaService;

    private InscricaoService inscricaoService;

    @BeforeEach
    void setUp() {
        inscricaoService = new InscricaoService(
                entityManager,
                inscricaoRepository,
                cursoRepository,
                participanteService,
                inscricaoConverter,
                tokenRepository,
                cursoService,
                servidorService,
                participanteRepository,
                emailService,
                frequenciaService);
    }

    @Test
    void deveResolverPublicoAlvoLabelParaInternosEExternos() {
        assertEquals("Membro", resolverLabelInterno(101, "Membro", "Promotor de Justiça"));
        assertEquals("Servidor", resolverLabelInterno(102, "Servidor", "Analista Ministerial"));
        assertEquals("Estagiário", resolverLabelInterno(103, "Estagiário", "Estagiário de Direito"));
        assertEquals("Assessor", resolverLabelInterno(104, "Servidor", "Assessor de Promotoria"));

        Participante externo = new Participante();
        externo.setTipo(TipoParticipanteEnum.EXTERNO);

        PublicoAlvo publicoExterno = PublicoAlvo.builder()
                .nome("Estudantes")
                .internoExterno("E")
                .build();
        publicoExterno.setId(22L);

        Inscricao inscricaoExterna = new Inscricao();
        inscricaoExterna.setParticipante(externo);
        inscricaoExterna.setPublicoAlvo(publicoExterno);

        when(inscricaoConverter.toDto(inscricaoExterna)).thenReturn(new InscricaoDto());
        when(participanteService.toEnrichedDto(externo)).thenReturn(new ParticipanteDto());

        InscricaoDto dtoExterno = inscricaoService.toDto(inscricaoExterna);
        assertEquals("Estudantes", dtoExterno.getPublicoAlvoLabel());
    }

    @Test
    void deveFiltrarPorPublicoAlvoInternoUsandoVinculoRhParaInscricoesExistentes() {
        PublicoAlvo membros = PublicoAlvo.builder().nome("Membros do MPPB").internoExterno("I").build();
        membros.setId(1L);
        PublicoAlvo servidores = PublicoAlvo.builder().nome("Servidores do MPPB").internoExterno("I").build();
        servidores.setId(2L);
        Curso curso = new Curso();
        curso.setId(10L);
        curso.setPublicosAlvo(Set.of(membros, servidores));

        Participante pMembro = new Participante();
        pMembro.setTipo(TipoParticipanteEnum.INTERNO);
        pMembro.setIdServidor(1001);
        Inscricao inscricaoMembro = new Inscricao();
        inscricaoMembro.setId(1L);
        inscricaoMembro.setParticipante(pMembro);

        Participante pServidor = new Participante();
        pServidor.setTipo(TipoParticipanteEnum.INTERNO);
        pServidor.setIdServidor(1002);
        Inscricao inscricaoServidor = new Inscricao();
        inscricaoServidor.setId(2L);
        inscricaoServidor.setParticipante(pServidor);

        ServidorProjection projMembro = mock(ServidorProjection.class);
        when(projMembro.getTipoCargoNome()).thenReturn("Membro");
        when(projMembro.getCargoNome()).thenReturn("Promotor de Justiça");

        ServidorProjection projServidor = mock(ServidorProjection.class);
        when(projServidor.getTipoCargoNome()).thenReturn("Servidor");
        when(projServidor.getCargoNome()).thenReturn("Analista");

        when(cursoRepository.findById(10L)).thenReturn(Optional.of(curso));
        when(inscricaoRepository.findAllByCursoIdWithFilters(10L, null, null, null, Pageable.unpaged()))
                .thenReturn(new PageImpl<>(List.of(inscricaoMembro, inscricaoServidor)));
        when(servidorService.buscarServidorPorId(1001)).thenReturn(Optional.of(projMembro));
        when(servidorService.buscarServidorPorId(1002)).thenReturn(Optional.of(projServidor));

        Page<Inscricao> resultado = inscricaoService.findAllByCursoId(10L, null, null, 1L, PageRequest.of(0, 10));

        assertEquals(1, resultado.getTotalElements());
        assertEquals(1L, resultado.getContent().get(0).getId());
    }

    @Test
    void deveFiltrarPorPublicoAlvoExternoNoRepositorio() {
        PublicoAlvo estudantes = PublicoAlvo.builder().nome("Estudantes").internoExterno("E").build();
        estudantes.setId(22L);
        Curso curso = new Curso();
        curso.setId(10L);
        curso.setPublicosAlvo(Set.of(estudantes));

        Pageable pageable = PageRequest.of(0, 10);
        when(cursoRepository.findById(10L)).thenReturn(Optional.of(curso));
        when(inscricaoRepository.findAllByCursoIdWithFilters(10L, null, null, 22L, pageable))
                .thenReturn(Page.empty(pageable));

        inscricaoService.findAllByCursoId(10L, null, null, 22L, pageable);

        verify(inscricaoRepository).findAllByCursoIdWithFilters(eq(10L), eq(null), eq(null), eq(22L), eq(pageable));
    }

    @Test
    void deveIncluirColunaPublicoAlvoNaExportacaoExcel() throws Exception {
        ParticipanteDto participante = new ParticipanteDto();
        participante.setNome("Flávia Cesarino");
        participante.setEmail("flavia@mppb.mp.br");
        participante.setTipo(TipoParticipanteEnum.INTERNO);

        InscricaoDto inscricao = new InscricaoDto();
        inscricao.setParticipante(participante);
        inscricao.setPublicoAlvoLabel("Membro");
        inscricao.setPcd(false);
        inscricao.setSituacao("INSCRITO");

        ByteArrayInputStream stream = InscricaoExcelExporter.exportToExcel(List.of(inscricao));
        try (Workbook workbook = new XSSFWorkbook(stream)) {
            Sheet sheet = workbook.getSheetAt(0);
            Row header = sheet.getRow(0);
            Row dataRow = sheet.getRow(1);
            assertEquals("Público-Alvo", header.getCell(2).getStringCellValue());
            assertEquals("Membro", dataRow.getCell(2).getStringCellValue());
        }
    }

    private String resolverLabelInterno(Integer idServidor, String tipoCargo, String cargo) {
        Participante participante = new Participante();
        participante.setTipo(TipoParticipanteEnum.INTERNO);
        participante.setIdServidor(idServidor);

        Inscricao inscricao = new Inscricao();
        inscricao.setParticipante(participante);

        ServidorProjection servidor = mock(ServidorProjection.class);
        when(servidor.getTipoCargoNome()).thenReturn(tipoCargo);
        when(servidor.getCargoNome()).thenReturn(cargo);
        when(servidorService.buscarServidorPorId(idServidor)).thenReturn(Optional.of(servidor));
        when(inscricaoConverter.toDto(inscricao)).thenReturn(new InscricaoDto());
        when(participanteService.toEnrichedDto(participante)).thenReturn(new ParticipanteDto());

        return inscricaoService.toDto(inscricao).getPublicoAlvoLabel();
    }
}
