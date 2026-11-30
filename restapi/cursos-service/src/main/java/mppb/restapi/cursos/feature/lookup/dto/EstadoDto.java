package mppb.restapi.cursos.feature.lookup.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class EstadoDto {

    private Long id;
    private String nome;
    private String sigla;
}

