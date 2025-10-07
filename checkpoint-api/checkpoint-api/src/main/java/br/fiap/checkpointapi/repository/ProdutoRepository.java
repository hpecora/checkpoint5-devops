package br.fiap.checkpointapi.repository;
import br.fiap.checkpointapi.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<Produto, Long> { }