package br.com.financas.financas_api.dto;

import br.com.financas.financas_api.entity.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO (Data Transfer Object) para a entidade Categoria.
 * Usado para transferir dados entre o cliente e o servidor de forma segura,
 * sem expor a entidade do banco de dados.
 *
 * A anotação 'record' do Java cria automaticamente os campos privados,
 * construtor, getters, toString(), equals() e hashCode().
 */
public record CategoriaDTO(
        Long id,

        @NotBlank(message = "O nome da categoria é obrigatório")
        @Size(min = 3, max = 50, message = "O nome deve ter entre 3 e 50 caracteres")
        String nome
) {
    /**
     * Construtor adicional que facilita a conversão de uma entidade Categoria
     * para este DTO.
     * @param categoria A entidade a ser convertida.
     */
    public CategoriaDTO(Categoria categoria) {
        this(categoria.getId(), categoria.getNome());
    }
}