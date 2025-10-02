package br.com.financas.financas_api.dto;

import br.com.financas.financas_api.entity.TipoLancamento;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record LancamentoRequestDTO(
        @NotBlank(message = "Descrição é obrigatória")
        @Size(min = 3, max = 100, message = "Descrição deve ter entre 3 e 100 caracteres")
        String descricao,

        @NotNull(message = "Valor é obrigatório")
        @Positive(message = "Valor deve ser positivo")
        BigDecimal valor,

        @NotNull(message = "Data é obrigatória")
        @FutureOrPresent(message = "Data não pode ser no passado")
        LocalDate data,

        @NotNull(message = "Tipo é obrigatório")
        TipoLancamento tipo,

        @NotNull(message = "ID da Categoria é obrigatório")
        Long categoriaId
        
) {}