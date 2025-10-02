package br.com.financas.financas_api.repository;

import br.com.financas.financas_api.entity.Categoria;
import br.com.financas.financas_api.entity.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
    boolean existsByCategoria(Categoria categoria);
}