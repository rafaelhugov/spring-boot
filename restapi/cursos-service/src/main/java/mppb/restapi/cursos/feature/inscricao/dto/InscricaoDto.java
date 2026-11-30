package mppb.restapi.cursos.feature.inscricao.dto;

import lombok.Data;
import mppb.restapi.cursos.feature.lookup.dto.EstadoDto;
import mppb.restapi.cursos.feature.lookup.dto.PublicoAlvoDto;
import mppb.restapi.cursos.feature.participante.dto.ParticipanteDto;

import java.time.LocalDateTime;

/**
 * DTO para representar os dados de uma inscrição na resposta da API.
 */
@Data
public class InscricaoDto {

    private Long id;
    private mppb.restapi.cursos.feature.curso.dto.CursoDto curso;
    private LocalDateTime dataInscricao;
    private String situacao;
    private Integer frequencia;
    private Boolean pcd;
    private String necessidadeEspecial;
    private Boolean cienciaCriteriosPublicoAlvo;
    private LocalDateTime dataCienciaCriteriosPublicoAlvo;
    private String criteriosPublicoAlvoDeclarados;
    private ParticipanteDto participante;
    private EstadoDto estado;
    private PublicoAlvoDto publicoAlvo;
    private Boolean possuiFrequenciaManual;

}
