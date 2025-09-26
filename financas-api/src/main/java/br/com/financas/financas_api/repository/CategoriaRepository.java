package br.com.financas.financas_api.repository;

import br.com.financas.financas_api.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    // Spring Data JPA vai entender este método e criar a query:
    // "SELECT c FROM Categoria c WHERE UPPER(c.nome) = UPPER(?1)"
    Optional<Categoria> findByNomeIgnoreCase(String nome);
}