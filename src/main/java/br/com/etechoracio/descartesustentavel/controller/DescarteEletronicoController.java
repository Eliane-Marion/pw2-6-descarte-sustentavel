
package br.com.etechoracio.descartesustentavel.controller;

import br.com.etechoracio.descartesustentavel.entity.DescarteEletronico;
import br.com.etechoracio.descartesustentavel.repository.DescarteEletronicoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/descartes")
public class DescarteEletronicoController {

    private final DescarteEletronicoRepository repository;

    public DescarteEletronicoController(DescarteEletronicoRepository repository) {
        this.repository = repository;
    }

    // Listar todos os descartes
    @GetMapping
    public ResponseEntity<List<DescarteEletronico>> listar() {
        List<DescarteEletronico> descartes = repository.findAll();

        return ResponseEntity.ok(descartes);
    }

    // Buscar descarte pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<DescarteEletronico> buscarPorId(@PathVariable Long id) {
        Optional<DescarteEletronico> descarte = repository.findById(id);

        if (descarte.isPresent()) {
            return ResponseEntity.ok(descarte.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Cadastrar um novo descarte
    @PostMapping
    public ResponseEntity<DescarteEletronico> cadastrar(@RequestBody DescarteEletronico descarte) {
        DescarteEletronico novoDescarte = repository.save(descarte);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoDescarte);
    }

    // Excluir descarte pelo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
