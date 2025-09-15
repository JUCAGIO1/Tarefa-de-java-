package com.example.api_produtos.controller;

import com.example.api_produtos.model.Categoria;
import com.example.api_produtos.repository.CategoriaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaRepository repository;

    // Construtor para injeção de dependência do repositório
    public CategoriaController(CategoriaRepository repository) {
        this.repository = repository;
    }

    // Endpoint para listar todas as categorias
    @GetMapping
    public List<Categoria> listar() {
        return repository.findAll();
    }

    // Endpoint para criar uma nova categoria
    @PostMapping
    public Categoria criar(@RequestBody Categoria categoria) {
        return repository.save(categoria);
    }
}