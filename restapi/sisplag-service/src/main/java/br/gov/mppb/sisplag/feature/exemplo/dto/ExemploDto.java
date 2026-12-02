package br.gov.mppb.sisplag.feature.exemplo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;
import lombok.*;
import mppb.restapi.common.core.validation.groups.Create;
import mppb.restapi.common.core.validation.groups.Update;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExemploDto {

    @NotNull(groups = {Update.class})
    @Null(groups = {Create.class})
    private Long id;

    @NotBlank(message = "O nome é obrigatório.")
    @Size(max = 255, message = "O nome não pode exceder 255 caracteres.")
    private String nome;

    @Size(max = 1000, message = "A descrição não pode exceder 1000 caracteres.")
    private String descricao;

    @NotNull(message = "O status ativo é obrigatório.")
    private Boolean ativo;
}
