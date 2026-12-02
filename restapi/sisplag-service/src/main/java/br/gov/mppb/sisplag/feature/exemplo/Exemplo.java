package br.gov.mppb.sisplag.feature.exemplo;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import mppb.restapi.common.core.entity.AbstractEntity;

@Entity
@Getter
@Setter
public class Exemplo extends AbstractEntity<Long> {

    private String nome;
    private String descricao;
    private Boolean ativo;
}
