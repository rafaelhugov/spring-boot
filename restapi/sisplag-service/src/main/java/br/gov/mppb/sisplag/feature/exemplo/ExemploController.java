package br.gov.mppb.sisplag.feature.exemplo;

import br.gov.mppb.sisplag.feature.exemplo.converter.ExemploConverter;
import br.gov.mppb.sisplag.feature.exemplo.dto.ExemploDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mppb.restapi.common.core.controller.AbstractController;
import mppb.restapi.common.core.validation.groups.Create;
import mppb.restapi.common.core.validation.groups.Update;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/exemplos")
@RequiredArgsConstructor
@Validated
@Tag(name = "Exemplo", description = "Endpoints de exemplo demonstrando os padrões de arquitetura do MPPB")
public class ExemploController extends AbstractController {

    private final ExemploService service;
    private final ExemploConverter converter;

    @Operation(summary = "Listar exemplos", description = "Retorna todos os registros de exemplo paginados")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Page<ExemploDto>> listAll(Pageable pageable, @RequestParam(required = false) String nome) {
        log.info("Recebida requisição para listar exemplos paginados. Busca: {}", nome);
        Page<Exemplo> entidades = service.findAll(nome, pageable);
        return ResponseEntity.ok(entidades.map(converter::toDto));
    }

    @Operation(summary = "Obter exemplo por ID", description = "Retorna um único registro de exemplo pelo seu ID")
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ExemploDto> findById(@PathVariable Long id) {
        log.info("Recebida requisição para buscar exemplo por ID: {}", id);
        return service.findById(id)
                .map(entidade -> ResponseEntity.ok(converter.toDto(entidade)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Criar exemplo", description = "Cria um novo registro de exemplo")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ExemploDto> save(@Validated({Create.class, Default.class}) @RequestBody ExemploDto dto) {
        log.info("Recebida requisição para salvar exemplo: {}", dto.getNome());
        Exemplo entidade = converter.toEntity(dto);
        Exemplo salvo = service.save(entidade);
        return ResponseEntity.status(HttpStatus.CREATED).body(converter.toDto(salvo));
    }

    @Operation(summary = "Atualizar exemplo", description = "Atualiza um registro de exemplo existente")
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ExemploDto> update(@PathVariable Long id, @Validated({Update.class, Default.class}) @RequestBody ExemploDto dto) {
        log.info("Recebida requisição para atualizar exemplo ID: {}", id);
        return service.findById(id)
                .map(existente -> {
                    dto.setId(id);
                    Exemplo entidade = converter.toEntity(dto);
                    Exemplo atualizado = service.save(entidade);
                    return ResponseEntity.ok(converter.toDto(atualizado));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Deletar exemplo", description = "Deleta logicamente ou fisicamente um registro de exemplo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Recebida requisição para deletar exemplo ID: {}", id);
        return service.findById(id)
                .map(entidade -> {
                    service.deleteById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}

