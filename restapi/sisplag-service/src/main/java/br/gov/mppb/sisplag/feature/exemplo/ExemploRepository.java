package br.gov.mppb.sisplag.feature.exemplo;

import mppb.restapi.common.core.repository.BaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public interface ExemploRepository extends BaseRepository<Exemplo, Long> {
    Page<Exemplo> findByNomeContainingIgnoreCase(String nome, Pageable pageable);
}
