package br.com.alves.uninter_trabalho_backend.repository;

import br.com.alves.uninter_trabalho_backend.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
