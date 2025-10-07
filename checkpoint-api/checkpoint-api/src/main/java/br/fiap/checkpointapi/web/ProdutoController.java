package br.fiap.checkpointapi.web;
import br.fiap.checkpointapi.domain.Produto;
import br.fiap.checkpointapi.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;



@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    private final ProdutoRepository repo;

    public ProdutoController(ProdutoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Produto> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscar(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto p) {
        Produto salvo = repo.save(p);
        return ResponseEntity.created(URI.create("/api/produtos/" + salvo.getId())).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @Valid @RequestBody Produto p) {
        return repo.findById(id)
                .map(existente -> {
                    existente.setNome(p.getNome());
                    existente.setPreco(p.getPreco());
                    existente.setQuantidade(p.getQuantidade());
                    Produto salvo = repo.save(existente);
                    return ResponseEntity.ok(salvo);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> remover(@PathVariable Long id) {
        return repo.findById(id)
                .map(e -> {
                    repo.delete(e);
                    return ResponseEntity.<Void>noContent().build();   // 204
                })
                .orElseGet(() -> ResponseEntity.<Void>notFound().build()); // 404
    }

}