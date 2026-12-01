package mppb.restapi.cursos.feature.inscricao.service;

import jakarta.persistence.EntityManager;
import mppb.restapi.common.core.error.BusinessRuleException;
import mppb.restapi.cursos.feature.common.service.EmailService;
import mppb.restapi.cursos.feature.common.service.ServidorService;
import mppb.restapi.cursos.feature.curso.entity.Curso;
import mppb.restapi.cursos.feature.curso.enums.StatusCursoEnum;
import mppb.restapi.cursos.feature.curso.repository.CursoRepository;
import mppb.restapi.cursos.feature.curso.service.CursoService;
import mppb.restapi.cursos.feature.frequencia.service.FrequenciaService;
import mppb.restapi.cursos.feature.inscricao.converter.InscricaoConverter;
import mppb.restapi.cursos.feature.inscricao.dto.InscricaoDto;
import mppb.restapi.cursos.feature.inscricao.entity.Inscricao;
import mppb.restapi.cursos.feature.inscricao.repository.InscricaoConfirmacaoTokenRepository;
import mppb.restapi.cursos.feature.inscricao.repository.InscricaoRepository;
import mppb.restapi.cursos.feature.lookup.dto.PublicoAlvoDto;
import mppb.restapi.cursos.feature.lookup.entities.Estado;
import mppb.restapi.cursos.feature.lookup.entities.PublicoAlvo;
import mppb.restapi.cursos.feature.lookup.repository.EstadoRepository;
import mppb.restapi.cursos.feature.participante.converter.ParticipanteConverter;
import mppb.restapi.cursos.feature.participante.dto.InscricaoPublicaDto;
import mppb.restapi.cursos.feature.participante.dto.ParticipanteDto;
import mppb.restapi.cursos.feature.participante.entity.Participante;
import mppb.restapi.cursos.feature.participante.enums.TipoParticipanteEnum;
import mppb.restapi.cursos.feature.participante.repository.ParticipanteRepository;
import mppb.restapi.cursos.feature.participante.service.ParticipanteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InscricaoServicePublicaUfPublicoAlvoTest {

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
    @Mock
    private EstadoRepository estadoRepository;
    @Mock
    private ParticipanteConverter participanteConverter;

    private InscricaoService inscricaoService;
    private ParticipanteService realParticipanteService;
    private UUID hash;
    private Curso curso;
    private Participante participante;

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

        realParticipanteService = new ParticipanteService(
                entityManager,
                participanteRepository,
                servidorService,
                participanteConverter,
                cursoRepository,
                estadoRepository);

        hash = UUID.randomUUID();
        PublicoAlvo externoCurso = PublicoAlvo.builder()
                .nome("Estudantes")
                .internoExterno("E")
                .build();
        externoCurso.setId(22L);

        curso = new Curso();
        curso.setId(1L);
        curso.setStatus(StatusCursoEnum.PUBLICADO);
        curso.setPublicosAlvo(Set.of(externoCurso));

        participante = Participante.builder()
                .nome("Maria Externa")
                .cpf("12345678901")
                .email("maria@example.com")
                .tipo(TipoParticipanteEnum.EXTERNO)
                .build();
        participante.setId(99L);
    }

    @Test
    void devePersistirPublicoAlvoNaInscricaoPublica() {
        when(cursoRepository.findByHashInscricao(hash)).thenReturn(Optional.of(curso));
        when(cursoService.isPeriodoInscricaoValido(curso)).thenReturn(true);
        when(participanteService.findOrCreateParticipanteExterno(any())).thenReturn(participante);
        when(inscricaoRepository.existsByCursoAndParticipante(curso, participante)).thenReturn(false);

        when(inscricaoRepository.save(any(Inscricao.class))).thenAnswer(inv -> inv.getArgument(0));

        InscricaoDto dtoEsperado = new InscricaoDto();
        dtoEsperado.setPublicoAlvo(PublicoAlvoDto.builder().id(22L).nome("Estudantes").internoExterno("E").build());
        when(inscricaoConverter.toDto(any(Inscricao.class))).thenReturn(dtoEsperado);
        when(participanteService.toEnrichedDto(participante)).thenReturn(new ParticipanteDto());

        InscricaoPublicaDto payload = InscricaoPublicaDto.builder()
                .nome("Maria Externa")
                .cpf("12345678901")
                .email("maria@example.com")
                .telefone("83999999999")
                .pcd(false)
                .idEstado(15L)
                .idPublicoAlvo(22L)
                .build();

        InscricaoDto resultado = inscricaoService.realizarInscricaoPublica(hash, payload);

        ArgumentCaptor<Inscricao> captor = ArgumentCaptor.forClass(Inscricao.class);
        verify(inscricaoRepository).save(captor.capture());
        assertEquals(22L, captor.getValue().getPublicoAlvo().getId());
        assertEquals("Estudantes", resultado.getPublicoAlvo().getNome());
    }

    @Test
    void deveFalharQuandoPublicoAlvoNaoInformado() {
        when(cursoRepository.findByHashInscricao(hash)).thenReturn(Optional.of(curso));
        when(cursoService.isPeriodoInscricaoValido(curso)).thenReturn(true);

        InscricaoPublicaDto payload = InscricaoPublicaDto.builder()
                .nome("Maria Externa")
                .cpf("12345678901")
                .idEstado(15L)
                .build();

        BusinessRuleException ex = assertThrows(BusinessRuleException.class,
                () -> inscricaoService.realizarInscricaoPublica(hash, payload));
        assertTrue(ex.getMessage().toLowerCase().contains("público-alvo"));
        verify(inscricaoRepository, never()).save(any());
    }

    @Test
    void deveRejeitarPublicoGeralNaoVinculadoAoCurso() {
        validarRejeicaoPublicoAlvo(10L);
    }

    @Test
    void deveRejeitarPublicoInternoMesmoQuandoVinculadoAoCurso() {
        PublicoAlvo interno = PublicoAlvo.builder().nome("Servidores do MPPB").internoExterno("I").build();
        interno.setId(30L);
        curso.setPublicosAlvo(Set.of(curso.publicosAlvoExternos().findFirst().orElseThrow(), interno));

        validarRejeicaoPublicoAlvo(30L);
    }

    private void validarRejeicaoPublicoAlvo(Long idPublicoAlvo) {
        when(cursoRepository.findByHashInscricao(hash)).thenReturn(Optional.of(curso));
        when(cursoService.isPeriodoInscricaoValido(curso)).thenReturn(true);
        InscricaoPublicaDto payload = InscricaoPublicaDto.builder().idPublicoAlvo(idPublicoAlvo).build();

        BusinessRuleException ex = assertThrows(BusinessRuleException.class,
                () -> inscricaoService.realizarInscricaoPublica(hash, payload));
        assertEquals("Selecione um público-alvo externo definido para este curso.", ex.getMessage());
        verifyNoInteractions(participanteService);
        verify(inscricaoRepository, never()).save(any());
    }

    @Test
    void devePersistirEAtualizarUfNoParticipanteExterno() {
        Estado pb = Estado.builder().nome("Paraíba").sigla("PB").build();
        pb.setId(15L);

        when(estadoRepository.findById(15L)).thenReturn(Optional.of(pb));
        when(participanteRepository.findById(99L)).thenReturn(Optional.of(participante));
        when(participanteRepository.save(any(Participante.class))).thenAnswer(inv -> inv.getArgument(0));

        InscricaoPublicaDto payload = InscricaoPublicaDto.builder()
                .participanteId(99L)
                .cpf("12345678901")
                .email("maria@example.com")
                .telefone("83999999999")
                .idEstado(15L)
                .idPublicoAlvo(22L)
                .build();

        Participante salvo = realParticipanteService.findOrCreateParticipanteExterno(payload);
        assertNotNull(salvo.getEstado());
        assertEquals("PB", salvo.getEstado().getSigla());
    }

    @Test
    void deveFalharQuandoUfNaoInformadaNoParticipanteExterno() {
        InscricaoPublicaDto payload = InscricaoPublicaDto.builder()
                .nome("Maria Externa")
                .cpf("12345678901")
                .idPublicoAlvo(22L)
                .build();

        BusinessRuleException ex = assertThrows(BusinessRuleException.class,
                () -> realParticipanteService.findOrCreateParticipanteExterno(payload));
        assertTrue(ex.getMessage().contains("UF"));
        verify(participanteRepository, never()).save(any());
    }
}
