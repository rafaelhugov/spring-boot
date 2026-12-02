package br.gov.mppb.sisplag.feature.exemplo;

import jakarta.persistence.EntityManager;
import mppb.restapi.common.core.service.AbstractService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ExemploService extends AbstractService<Exemplo, Long> {

    private final ExemploRepository repository;

    public ExemploService(EntityManager entityManager, ExemploRepository repository) {
        super(entityManager, repository);
        this.repository = repository;
    }

    public Page<Exemplo> findAll(String search, Pageable pageable) {
        if (search != null && !search.trim().isEmpty()) {
            return repository.findByNomeContainingIgnoreCase(search, pageable);
        }
        return repository.findAll(pageable);
    }
}
