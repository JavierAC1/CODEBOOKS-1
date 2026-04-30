package com.universidad.codebooks.controller;

import com.universidad.codebooks.model.Libro;
import com.universidad.codebooks.service.LibroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ═══════════════════════════════════════════════════
// CLASE 2 · LibroController.java
// CAMBIO RESPECTO A CLASE 1: se agregan cuatro endpoints
// de búsqueda que usan las consultas personalizadas.
// ═══════════════════════════════════════════════════

@RestController
@RequestMapping("/api/libros")
@RequiredArgsConstructor
public class LibroController {

    private final LibroService libroService;

    // ── SIN CAMBIO DESDE CLASE 1 ─────────────────────
    @GetMapping
    public ResponseEntity<List<Libro>> obtenerTodos() {
        return ResponseEntity.ok(libroService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        return libroService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Libro> crear(@Valid @RequestBody Libro libro) {
        return ResponseEntity.status(201).body(libroService.guardar(libro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @Valid @RequestBody Libro datos) {
        return libroService.obtenerPorId(id)
                .map(e -> { datos.setId(id); return ResponseEntity.ok(libroService.guardar(datos)); })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (libroService.obtenerPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ── NUEVOS ENDPOINTS CLASE 2 ──────────────────────
    // @RequestParam captura el parámetro de la URL: ?titulo=clean
    // GET /api/libros/buscar?titulo=clean  → Query Method
    @GetMapping("/buscar")
    public ResponseEntity<List<Libro>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(libroService.buscarPorTitulo(titulo));
    }

    // GET /api/libros/categoria/1  → @Query JPQL
    @GetMapping("/categoria/{id}")
    public ResponseEntity<List<Libro>> buscarPorCategoria(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.buscarPorCategoria(id));
    }

    // GET /api/libros/presupuesto?max=40.0  → @Query JPQL ordenado
    @GetMapping("/presupuesto")
    public ResponseEntity<List<Libro>> bajoPresupuesto(@RequestParam Double max) {
        return ResponseEntity.ok(libroService.buscarBajoPresupuesto(max));
    }

    // GET /api/libros/buscar-nativo?texto=sql  → SQL nativo
    @GetMapping("/buscar-nativo")
    public ResponseEntity<List<Libro>> buscarNativo(@RequestParam String texto) {
        return ResponseEntity.ok(libroService.buscarPorTituloNativo(texto));
    }
}
