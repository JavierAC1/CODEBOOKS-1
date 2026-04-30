package com.universidad.codebooks.service;

import com.universidad.codebooks.model.Libro;
import com.universidad.codebooks.repository.LibroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// ═══════════════════════════════════════════════════
// CLASE 2 · LibroService.java
// CAMBIO RESPECTO A CLASE 1: se agregan métodos que
// delegan a las nuevas consultas del Repository.
// ═══════════════════════════════════════════════════

@Service
@RequiredArgsConstructor
public class LibroService {

    private final LibroRepository libroRepository;

    // Sin cambio
    public List<Libro> obtenerTodos() { return libroRepository.findAll(); }
    public Optional<Libro> obtenerPorId(Long id) { return libroRepository.findById(id); }
    public Libro guardar(Libro libro) { return libroRepository.save(libro); }
    public void eliminar(Long id) { libroRepository.deleteById(id); }

    // ── NUEVOS MÉTODOS CLASE 2 ───────────────────────
    // El Service delega al Repository. Encapsula la llamada
    // para que el Controller no conozca los detalles del repo.

    // Usa Query Method
    public List<Libro> buscarPorTitulo(String texto) {
        return libroRepository.findByTituloContainingIgnoreCase(texto);
    }

    // Usa @Query JPQL
    public List<Libro> buscarPorCategoria(Long categoriaId) {
        return libroRepository.findByCategoriaId(categoriaId);
    }

    // Usa @Query JPQL con precio máximo
    public List<Libro> buscarBajoPresupuesto(Double precioMax) {
        return libroRepository.findLibrosBajoPresupuesto(precioMax);
    }

    // Usa SQL nativo
    public List<Libro> buscarPorTituloNativo(String texto) {
        return libroRepository.buscarPorTituloNativo(texto);
    }
}
