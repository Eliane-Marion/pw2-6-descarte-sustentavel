
package br.com.etechoracio.descartesustentavel.controller;

import br.com.etechoracio.descartesustentavel.entity.DescarteEletronico;
import br.com.etechoracio.descartesustentavel.repository.DescarteEletronicoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;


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
    public ResponseEntity<DescarteEletronico> cadastrar(@Valid @RequestBody DescarteEletronico descarte) {
        descarte.setPontosGerados(0);
        descarte.setValidado(false);

        DescarteEletronico novoDescarte = repository.save(descarte);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoDescarte);
    }

    // Computar pontos do descarte
    @PostMapping("/{id}/computar-pontos")
    public ResponseEntity<DescarteEletronico> computarPontos(@PathVariable Long id) {
        Optional<DescarteEletronico> resultado = repository.findById(id);

        if (resultado.isPresent()) {
            DescarteEletronico descarte = resultado.get();

            if (descarte.getValidado() == true) {
                return ResponseEntity.badRequest().build();
            }

            if (descarte.getPesoGramas() <= 0) {
                return ResponseEntity.badRequest().build();
            }

            int fator = 2;

            if (descarte.getTipoItem().equals("BATERIA")) {
                fator = 5;
            } else if (descarte.getTipoItem().equals("PLACA")) {
                fator = 4;
            } else if (descarte.getTipoItem().equals("CELULAR_ANTIGO")) {
                fator = 10;
            }

            int pontos = (int) ((descarte.getPesoGramas() / 100.0) * fator);

            descarte.setPontosGerados(pontos);
            descarte.setValidado(true);

            DescarteEletronico atualizado = repository.save(descarte);

            return ResponseEntity.ok(atualizado);
        }

        return ResponseEntity.notFound().build();
    }

    // Excluir descarte pelo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (descarte.getValidado() == true) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        repository.deleteById(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
