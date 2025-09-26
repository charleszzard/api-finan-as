package br.com.financas.financas_api.service;

import br.com.financas.financas_api.exception.RegraDeNegocioException; // Criaremos essa exceção
import br.com.financas.financas_api.entity.Categoria;
import br.com.financas.financas_api.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    /**
     * Salva uma nova categoria no banco de dados.
     * Antes de salvar, verifica se já não existe uma categoria com o mesmo nome.
     * @param categoria A categoria a ser salva.
     * @return A categoria salva com o ID preenchido.
     */
    public Categoria salvar(Categoria categoria) {
        // Regra de negócio: não permitir categorias com nomes duplicados (ignorando maiúsculas/minúsculas)
        Optional<Categoria> categoriaExistente = categoriaRepository.findByNomeIgnoreCase(categoria.getNome());

        if (categoriaExistente.isPresent()) {
            throw new RegraDeNegocioException("Já existe uma categoria cadastrada com este nome.");
        }

        return categoriaRepository.save(categoria);
    }

    /**
     * Lista todas as categorias cadastradas.
     * @return Uma lista de todas as categorias.
     */
    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    /**
     * Busca uma categoria específica pelo seu ID.
     * @param id O ID da categoria.
     * @return um Optional contendo a categoria se encontrada, ou um Optional vazio caso contrário.
     */
    public Optional<Categoria> buscarPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    /**
     * Deleta uma categoria pelo seu ID.
     * @param id O ID da categoria a ser deletada.
     */
    public void deletar(Long id) {
        // Opcional: Adicionar lógica para verificar se a categoria está em uso antes de deletar.
        categoriaRepository.deleteById(id);
    }
}