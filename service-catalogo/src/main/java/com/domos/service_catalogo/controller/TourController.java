package main.java.com.domos.service_catalogo.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
public class TourController {

    @Autowired
    private TourService tourService;

    @GetMapping
    public ResponseEntity<List<Tour>> listar() {
        return ResponseEntity.ok(tourService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tour> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tourService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Tour> crear(@Valid @RequestBody Tour tour) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tourService.guardar(tour));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tour> actualizar(@PathVariable Long id, @Valid @RequestBody Tour tour) {
        return ResponseEntity.ok(tourService.actualizar(id, tour));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tourService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
