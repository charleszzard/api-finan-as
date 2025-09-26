package br.com.financas.financas_api.controller;

import br.com.financas.financas_api.dto.LancamentoRequestDTO;
import br.com.financas.financas_api.dto.LancamentoResponseDTO;
import br.com.financas.financas_api.entity.Lancamento;
import br.com.financas.financas_api.service.LancamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lancamentos")
public class LancamentoController {

    @Autowired
    private LancamentoService lancamentoService;

    /**
     * Cria um novo lançamento a partir de um DTO, validando os dados de entrada.
     */
    @PostMapping
    public ResponseEntity<LancamentoResponseDTO> adicionar(@RequestBody @Valid LancamentoRequestDTO dto) {
        Lancamento lancamentoSalvo = lancamentoService.salvar(dto);
        LancamentoResponseDTO responseDTO = new LancamentoResponseDTO(lancamentoSalvo);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    /**
     * Lista todos os lançamentos, retornando uma lista de DTOs.
     */
    @GetMapping
    public ResponseEntity<List<LancamentoResponseDTO>> listarTodos() {
        List<LancamentoResponseDTO> responseList = lancamentoService.listarTodos().stream()
                .map(LancamentoResponseDTO::new) // Converte cada entidade para um DTO de resposta
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseList);
    }

    /**
     * Busca um lançamento por ID, retornando um DTO.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LancamentoResponseDTO> buscarPorId(@PathVariable Long id) {
        return lancamentoService.buscarPorId(id)
                .map(lancamento -> ResponseEntity.ok(new LancamentoResponseDTO(lancamento))) // Converte a entidade para DTO
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Deleta um lançamento por ID.
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        lancamentoService.deletar(id);
    }

    /**
     * Atualiza um lançamento existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LancamentoResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid LancamentoRequestDTO dto) {
        Lancamento lancamentoAtualizado = lancamentoService.atualizar(id, dto);
        // Reutiliza o construtor do DTO para um código mais limpo
        return ResponseEntity.ok(new LancamentoResponseDTO(lancamentoAtualizado));
    }
}