package mppb.restapi.cursos.feature.lookup.repository;

import mppb.restapi.common.core.repository.BaseRepository;
import mppb.restapi.cursos.feature.lookup.entities.Estado;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstadoRepository extends BaseRepository<Estado, Long> {

    List<Estado> findAllByOrderBySiglaAsc();

    @Query(value = """
            SELECT e.*
            FROM public.estado e
            JOIN public.pais p ON p.id = e.id_pais
            WHERE UPPER(p.nome) IN ('BRASIL', 'BRAZIL')
            ORDER BY e.sigla ASC
            """, nativeQuery = true)
    List<Estado> findAllBrasilOrderBySiglaAsc();
}

