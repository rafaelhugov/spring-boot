package mppb.restapi.cursos.feature.inscricao.service;

import jakarta.persistence.EntityManager;
import mppb.restapi.common.core.error.BusinessRuleException;
import mppb.restapi.common.core.error.NotFoundException;
import mppb.restapi.cursos.feature.common.projection.ServidorProjection;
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
import mppb.restapi.cursos.feature.lookup.entities.PublicoAlvo;
import mppb.restapi.cursos.feature.participante.dto.CriarInscricaoDto;
import mppb.restapi.cursos.feature.participante.dto.ParticipanteDto;
import mppb.restapi.cursos.feature.participante.entity.Participante;
import mppb.restapi.cursos.feature.participante.enums.TipoParticipanteEnum;
import mppb.restapi.cursos.feature.participante.repository.ParticipanteRepository;
import mppb.restapi.cursos.feature.participante.service.ParticipanteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InscricaoServicePublicoInternoEstagiarioTest {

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
    private Curso curso;
    private UUID hash;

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

        hash = UUID.randomUUID();
        PublicoAlvo estagiarios = new PublicoAlvo();
        estagiarios.setNome("Estagiários");
        estagiarios.setInternoExterno("I");

        curso = new Curso();
        curso.setId(1L);
        curso.setHashInscricao(hash);
        curso.setStatus(StatusCursoEnum.PUBLICADO);
        curso.setInscricaoDataInicial(LocalDateTime.now().minusDays(1));
        curso.setInscricaoDataFinal(LocalDateTime.now().plusDays(5));
        curso.setRealizacaoDataInicial(LocalDateTime.now().plusDays(10));
        curso.setRealizacaoDataFinal(LocalDateTime.now().plusDays(11));
        curso.setPublicosAlvo(Set.of(estagiarios));
    }

    @Test
    void verificarParticipanteParaInscricaoBloqueiaCpfComLoginInstitucionalAtivo() {
        when(cursoRepository.findByHashInscricao(hash)).thenReturn(Optional.of(curso));
        when(cursoService.isPeriodoInscricaoValido(curso)).thenReturn(true);
        when(participanteRepository.findByCpf("11621927474")).thenReturn(Optional.empty());
        when(servidorService.possuiLoginInstitucionalAtivoPorCpf("11621927474")).thenReturn(true);

        BusinessRuleException ex = assertThrows(BusinessRuleException.class,
                () -> inscricaoService.verificarParticipanteParaInscricao(hash, "11621927474"));

        assertEquals(
                "Este CPF pertence a um membro, servidor ou estagiário com acesso institucional. Por favor, utilize a aba 'Público Interno'.",
                ex.getMessage());
    }

    @Test
    void verificarParticipanteParaInscricaoPermiteCadastroExternoQuandoSemLoginInstitucional() {
        when(cursoRepository.findByHashInscricao(hash)).thenReturn(Optional.of(curso));
        when(cursoService.isPeriodoInscricaoValido(curso)).thenReturn(true);
        when(participanteRepository.findByCpf("11621927474")).thenReturn(Optional.empty());
        when(servidorService.possuiLoginInstitucionalAtivoPorCpf("11621927474")).thenReturn(false);

        assertThrows(NotFoundException.class,
                () -> inscricaoService.verificarParticipanteParaInscricao(hash, "11621927474"));
    }

    @Test
    void inscreverInternoAceitaEstagiarioQuandoPublicoAlvoForEstagiarios() {
        CriarInscricaoDto dto = new CriarInscricaoDto();
        dto.setTipo(TipoParticipanteEnum.INTERNO.name());
        dto.setIdServidor(1260157);
        dto.setPcd(false);

        Participante participante = new Participante();
        participante.setId(99L);
        participante.setTipo(TipoParticipanteEnum.INTERNO);
        participante.setIdServidor(1260157);

        when(cursoRepository.findById(1L)).thenReturn(Optional.of(curso));
        when(servidorService.buscarServidorPorId(1260157)).thenReturn(Optional.of(estagiarioProjection()));
        when(participanteService.findOrCreateParticipante(dto)).thenReturn(participante);
        when(inscricaoRepository.existsByCursoAndParticipante(curso, participante)).thenReturn(false);
        when(inscricaoRepository.save(any(Inscricao.class))).thenAnswer(inv -> inv.getArgument(0));
        when(inscricaoConverter.toDto(any(Inscricao.class))).thenReturn(new InscricaoDto());
        when(participanteService.toEnrichedDto(participante)).thenReturn(new ParticipanteDto());

        assertDoesNotThrow(() -> inscricaoService.inscrever(1L, dto));
    }

    @Test
    void inscreverInternoAceitaMembroQuandoPublicoAlvoForMembrosDoMppb() {
        PublicoAlvo membrosMppb = new PublicoAlvo();
        membrosMppb.setNome("MEMBROS DO MPPB");
        membrosMppb.setInternoExterno("I");
        curso.setPublicosAlvo(Set.of(membrosMppb));

        CriarInscricaoDto dto = new CriarInscricaoDto();
        dto.setTipo(TipoParticipanteEnum.INTERNO.name());
        dto.setIdServidor(1257115);
        dto.setPcd(false);

        Participante participante = new Participante();
        participante.setId(100L);
        participante.setTipo(TipoParticipanteEnum.INTERNO);
        participante.setIdServidor(1257115);

        when(cursoRepository.findById(1L)).thenReturn(Optional.of(curso));
        when(servidorService.buscarServidorPorId(1257115)).thenReturn(Optional.of(membroProjection()));
        when(participanteService.findOrCreateParticipante(dto)).thenReturn(participante);
        when(inscricaoRepository.existsByCursoAndParticipante(curso, participante)).thenReturn(false);
        when(inscricaoRepository.save(any(Inscricao.class))).thenAnswer(inv -> inv.getArgument(0));
        when(inscricaoConverter.toDto(any(Inscricao.class))).thenReturn(new InscricaoDto());
        when(participanteService.toEnrichedDto(participante)).thenReturn(new ParticipanteDto());

        assertDoesNotThrow(() -> inscricaoService.inscrever(1L, dto));
    }

    private ServidorProjection estagiarioProjection() {
        return new ServidorProjection() {
            @Override
            public Integer getId() {
                return 1260157;
            }

            @Override
            public Integer getIdPessoa() {
                return 100;
            }

            @Override
            public String getNome() {
                return "Estagiaria Teste";
            }

            @Override
            public String getCargoNome() {
                return "ESTAGIÁRIO VOLUNTÁRIO";
            }

            @Override
            public String getTipoCargoNome() {
                return "Servidor";
            }

            @Override
            public String getServidorMatricula() {
                return "9981478";
            }

            @Override
            public String getSituacao() {
                return "ATIVO";
            }

            @Override
            public String getEmail() {
                return "estagiaria@mppb.mp.br";
            }

            @Override
            public String getTelefone() {
                return null;
            }

            @Override
            public String getCpf() {
                return "11621927474";
            }

            @Override
            public LocalDate getDataSaida() {
                return null;
            }

            @Override
            public String getLotacaoNome() {
                return null;
            }

            @Override
            public String getDesignacaoNome() {
                return null;
            }
        };
    }

    private ServidorProjection membroProjection() {
        return new ServidorProjection() {
            @Override
            public Integer getId() {
                return 1257115;
            }

            @Override
            public Integer getIdPessoa() {
                return 101;
            }

            @Override
            public String getNome() {
                return "Membro Teste";
            }

            @Override
            public String getCargoNome() {
                return "3º Promotor de Justiça";
            }

            @Override
            public String getTipoCargoNome() {
                return "Membro";
            }

            @Override
            public String getServidorMatricula() {
                return "7020082";
            }

            @Override
            public String getSituacao() {
                return "ATIVO";
            }

            @Override
            public String getEmail() {
                return "membro@mppb.mp.br";
            }

            @Override
            public String getTelefone() {
                return null;
            }

            @Override
            public String getCpf() {
                return "03163373402";
            }

            @Override
            public LocalDate getDataSaida() {
                return null;
            }

            @Override
            public String getLotacaoNome() {
                return null;
            }

            @Override
            public String getDesignacaoNome() {
                return null;
            }
        };
    }
}

