package br.com.financas.financas_api.service;

import br.com.financas.financas_api.dto.LancamentoRequestDTO;
import br.com.financas.financas_api.entity.Categoria;
import br.com.financas.financas_api.entity.Lancamento;
import br.com.financas.financas_api.exception.RecursoNaoEncontradoException;
import br.com.financas.financas_api.repository.CategoriaRepository;
import br.com.financas.financas_api.repository.LancamentoRepository;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LancamentoService {

    // Injeção de dependências organizadas no topo da classe
    @Autowired
    private LancamentoRepository lancamentoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    /**
     * Salva um novo lançamento a partir de um DTO.
     * Valida se a categoria associada existe antes de salvar.
     */
    public Lancamento salvar(LancamentoRequestDTO dto) {
        // Busca a categoria pelo ID informado no DTO
        Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com o ID: " + dto.categoriaId()));

        // Cria a entidade Lancamento a partir dos dados do DTO
        Lancamento lancamento = new Lancamento();
        lancamento.setDescricao(dto.descricao());
        lancamento.setValor(dto.valor());
        lancamento.setData(dto.data());
        lancamento.setTipo(dto.tipo());
        lancamento.setCategoria(categoria); // Associa a categoria encontrada

        return lancamentoRepository.save(lancamento);
    }
    
    /**
     * Salva uma entidade Lancamento que já vem pronta.
     * Usado para atualizações ou cenários mais simples.
     */
    public Lancamento salvar(Lancamento lancamento) {
        return lancamentoRepository.save(lancamento);
    }

    /**
     * Lista todos os lançamentos existentes.
     */
    public List<Lancamento> listarTodos() {
        return lancamentoRepository.findAll();
    }

    /**
     * Busca um lançamento pelo seu ID.
     */
    public Optional<Lancamento> buscarPorId(Long id) {
        return lancamentoRepository.findById(id);
    }

    /**
     * Deleta um lançamento pelo seu ID.
     */
    public void deletar(Long id) {
        // Adicionar validação se o recurso existe antes de deletar seria uma boa prática
        if (!lancamentoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Lançamento não encontrado com o ID: " + id);
        }
        lancamentoRepository.deleteById(id);
    }

    public Lancamento atualizar(Long id, LancamentoRequestDTO dto) {
    // Primeiro, verifica se o lançamento a ser atualizado existe
    Lancamento lancamentoExistente = lancamentoRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Lançamento não encontrado com o ID: " + id));

    // Verifica se a nova categoria existe
    Categoria categoria = categoriaRepository.findById(dto.categoriaId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com o ID: " + dto.categoriaId()));

    // Atualiza os dados do lançamento existente com os dados do DTO
    lancamentoExistente.setDescricao(dto.descricao());
    lancamentoExistente.setValor(dto.valor());
    lancamentoExistente.setData(dto.data());
    lancamentoExistente.setTipo(dto.tipo());
    lancamentoExistente.setCategoria(categoria);

    // Salva as alterações
    return lancamentoRepository.save(lancamentoExistente);
}
}