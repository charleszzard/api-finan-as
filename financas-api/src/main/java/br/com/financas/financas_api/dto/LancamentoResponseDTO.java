package br.com.financas.financas_api.dto;

import br.com.financas.financas_api.entity.Lancamento;
import br.com.financas.financas_api.entity.TipoLancamento;
import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoResponseDTO(
        Long id,
        String descricao,
        BigDecimal valor,
        LocalDate data,
        TipoLancamento tipo,
        String nomeCategoria // Ótima ideia retornar apenas o nome!
) {
    /**
     * Construtor que mapeia a entidade Lancamento para este DTO.
     * Protege contra categoria nula para evitar NullPointerException.
     */
    public LancamentoResponseDTO(Lancamento lancamento) {
        this(
            lancamento.getId(),
            lancamento.getDescricao(),
            lancamento.getValor(),
            lancamento.getData(),
            lancamento.getTipo(),
            (lancamento.getCategoria() != null) ? lancamento.getCategoria().getNome() : null
        );
    }
}
