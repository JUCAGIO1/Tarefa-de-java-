package com.example.api_produtos.controller;

// IMPORTS CORRIGIDOS:
import com.example.api_produtos.model.Dispositivo;
import com.example.api_produtos.repository.DispositivoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dispositivos")
public class DispositivoController {

    private final DispositivoRepository repository;

    public DispositivoController(DispositivoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Dispositivo> listarDispositivos() {
        return repository.findAll();
    }

    @PostMapping
    public Dispositivo cadastrarDispositivo(@RequestBody Dispositivo novoDispositivo) {
        novoDispositivo.setLigado(false);
        return repository.save(novoDispositivo);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Dispositivo> alterarEstado(@PathVariable Long id, @RequestBody Map<String, Boolean> estado) {
        return repository.findById(id)
                .map(dispositivo -> {
                    dispositivo.setLigado(estado.get("ligado"));
                    return ResponseEntity.ok(repository.save(dispositivo));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}