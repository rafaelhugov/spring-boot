package br.gov.mppb.sisplag.feature.exemplo.converter;

import br.gov.mppb.sisplag.feature.exemplo.Exemplo;
import br.gov.mppb.sisplag.feature.exemplo.dto.ExemploDto;
import mppb.restapi.common.core.converter.EntityConverterImpl;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class ExemploConverter extends EntityConverterImpl<ExemploDto, Exemplo> {

    public ExemploConverter(ModelMapper modelMapper) {
        super(modelMapper);
    }
}
