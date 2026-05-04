package com.kulturapp.kulturapp.controller;

import com.kulturapp.kulturapp.model.Uczestnik;
import com.kulturapp.kulturapp.service.UczestnikService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/uczestnicy")
public class UczestnikController {

    private final UczestnikService uczestnikService;

    public UczestnikController(UczestnikService uczestnikService) {
        this.uczestnikService = uczestnikService;
    }

    @GetMapping
    public Page<Uczestnik> pobierzWszystkich(
            @RequestParam(defaultValue = "0") int strona,
            @RequestParam(defaultValue = "10") int rozmiar) {
        return uczestnikService.pobierzWszystkich(PageRequest.of(strona, rozmiar));
    }

    @GetMapping("/{id}")
    public Uczestnik pobierzPoId(@PathVariable Long id) {
        return uczestnikService.pobierzPoId(id)
                .orElseThrow(() -> new RuntimeException("Uczestnik nie znaleziony"));
    }

    @GetMapping("/najaktywniejszy")
    public Optional<Uczestnik> najaktywniejszy() {
        return uczestnikService.znajdzNajaktywniejszego();
    }

    @PostMapping
    public Uczestnik dodaj(@RequestBody Uczestnik uczestnik) {
        return uczestnikService.zapisz(uczestnik);
    }

    @PostMapping("/{uczestnikId}/zapisz/{wydarzenieId}")
    public Uczestnik zapiszNaWydarzenie(
            @PathVariable Long uczestnikId,
            @PathVariable Long wydarzenieId) {
        return uczestnikService.zapiszNaWydarzenie(uczestnikId, wydarzenieId);
    }

    @DeleteMapping("/{id}")
    public void usun(@PathVariable Long id) {
        uczestnikService.usun(id);
    }
}
