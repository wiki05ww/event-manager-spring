package com.kulturapp.kulturapp.controller;

import com.kulturapp.kulturapp.model.TypWydarzenia;
import com.kulturapp.kulturapp.repository.TypWydarzeniaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/typy")
public class TypWydarzeniaController {

    private final TypWydarzeniaRepository typWydarzeniaRepository;

    public TypWydarzeniaController(TypWydarzeniaRepository typWydarzeniaRepository) {
        this.typWydarzeniaRepository = typWydarzeniaRepository;
    }

    @GetMapping
    public List<TypWydarzenia> pobierzWszystkie() {
        return typWydarzeniaRepository.findAll();
    }

    @GetMapping("/{id}")
    public TypWydarzenia pobierzPoId(@PathVariable Long id) {
        return typWydarzeniaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Typ nie znaleziony"));
    }

    @PostMapping
    public TypWydarzenia dodaj(@RequestBody TypWydarzenia typ) {
        return typWydarzeniaRepository.save(typ);
    }

    @DeleteMapping("/{id}")
    public void usun(@PathVariable Long id) {
        typWydarzeniaRepository.deleteById(id);
    }
}
