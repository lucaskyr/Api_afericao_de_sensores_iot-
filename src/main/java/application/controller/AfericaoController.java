package application.controller;

import application.model.Afericao;
import application.repository.AfericaoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/afericoes")
public class AfericaoController {

    private final AfericaoRepository repository;

    public AfericaoController(AfericaoRepository repository) {
        this.repository = repository;
    }

    // GET /afericoes
    @GetMapping
    public List<Afericao> list() {
        return repository.findAll();
    }

    // GET /afericoes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Afericao> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /afericoes (requires auth)
    @PostMapping
    public ResponseEntity<Afericao> create(@RequestBody Afericao body) {
        Afericao saved = repository.save(body);
        return ResponseEntity.created(URI.create("/afericoes/" + saved.getId())).body(saved);
    }

    // PUT /afericoes/{id} (requires auth)
    @PutMapping("/{id}")
    public ResponseEntity<Afericao> update(@PathVariable Long id, @RequestBody Afericao body) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setIdSensor(body.getIdSensor());
                    existing.setUnidade(body.getUnidade());
                    existing.setValor(body.getValor());
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /afericoes/{id} (requires auth)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
