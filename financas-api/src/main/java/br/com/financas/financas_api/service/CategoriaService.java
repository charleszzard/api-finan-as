package br.com.financas.financas_api.service;

import br.com.financas.financas_api.dto.CategoriaDTO;
import br.com.financas.financas_api.entity.Categoria;
import br.com.financas.financas_api.exception.RecursoNaoEncontradoException;
import br.com.financas.financas_api.exception.RegraDeNegocioException;
import br.com.financas.financas_api.repository.CategoriaRepository;
import br.com.financas.financas_api.repository.LancamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final LancamentoRepository lancamentoRepository;

    // Injeção de dependências via construtor (padrão moderno)
    public CategoriaService(CategoriaRepository categoriaRepository, LancamentoRepository lancamentoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.lancamentoRepository = lancamentoRepository;
    }

    // Trabalha recebendo e retornando DTO
    public CategoriaDTO salvar(CategoriaDTO dto) {
        if (categoriaRepository.findByNomeIgnoreCase(dto.nome()).isPresent()) {
            throw new RegraDeNegocioException("Já existe uma categoria cadastrada com este nome.");
        }
        Categoria categoria = new Categoria();
        categoria.setNome(dto.nome());
        Categoria categoriaSalva = categoriaRepository.save(categoria);
        return new CategoriaDTO(categoriaSalva);
    }

    // Retorna uma lista de DTOs
    public List<CategoriaDTO> listarTodas() {
        return categoriaRepository.findAll()
                .stream()
                .map(CategoriaDTO::new)
                .collect(Collectors.toList());
    }

    // Busca e retorna um Optional de DTO
    public Optional<CategoriaDTO> buscarDtoPorId(Long id) {
        return categoriaRepository.findById(id)
                .map(CategoriaDTO::new);
    }

    // Método de atualização que estava faltando
    public CategoriaDTO atualizar(Long id, CategoriaDTO dto) {
        Categoria categoriaExistente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com o ID: " + id));

        Optional<Categoria> categoriaComMesmoNome = categoriaRepository.findByNomeIgnoreCase(dto.nome());
        if (categoriaComMesmoNome.isPresent() && !categoriaComMesmoNome.get().getId().equals(id)) {
            throw new RegraDeNegocioException("Já existe outra categoria cadastrada com este nome.");
        }
        
        categoriaExistente.setNome(dto.nome());
        Categoria categoriaSalva = categoriaRepository.save(categoriaExistente);
        return new CategoriaDTO(categoriaSalva);
    }

    // Método de deleção com regra de negócio
    public void deletar(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com o ID: " + id));

        if (lancamentoRepository.existsByCategoria(categoria)) {
            throw new RegraDeNegocioException("Não é possível excluir a categoria, pois ela já está associada a lançamentos.");
        }
        
        categoriaRepository.deleteById(id);
    }
}