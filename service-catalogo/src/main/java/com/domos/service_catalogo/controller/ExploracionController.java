package main.java.com.domos.service_catalogo.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exploraciones")
public class ExploracionController {

    @Autowired
    private ExploracionService exploracionService;

    @GetMapping
    public ResponseEntity<List<Exploracion>> listar() {
        return ResponseEntity.ok(exploracionService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exploracion> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(exploracionService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Exploracion> crear(@Valid @RequestBody Exploracion exploracion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(exploracionService.guardar(exploracion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Exploracion> actualizar(@PathVariable Long id, @Valid @RequestBody Exploracion exploracion) {
        return ResponseEntity.ok(exploracionService.actualizar(id, exploracion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        exploracionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
