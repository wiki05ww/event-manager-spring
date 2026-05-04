package com.kulturapp.kulturapp.controller;

import com.kulturapp.kulturapp.model.Wydarzenie;
import com.kulturapp.kulturapp.service.WydarzenieService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/wydarzenia")
public class WydarzenieController {

    private final WydarzenieService wydarzenieService;

    public WydarzenieController(WydarzenieService wydarzenieService) {
        this.wydarzenieService = wydarzenieService;
    }

    @GetMapping
    public Page<Wydarzenie> pobierzWszystkie(
            @RequestParam(defaultValue = "0") int strona,
            @RequestParam(defaultValue = "10") int rozmiar) {
        return wydarzenieService.pobierzWszystkie(PageRequest.of(strona, rozmiar));
    }

    @GetMapping("/{id}")
    public Wydarzenie pobierzPoId(@PathVariable Long id) {
        return wydarzenieService.pobierzPoId(id)
                .orElseThrow(() -> new RuntimeException("Wydarzenie nie znalezione"));
    }

    @GetMapping("/filtruj/typ")
    public Page<Wydarzenie> filtrujPoTypie(
            @RequestParam String typ,
            @RequestParam(defaultValue = "0") int strona,
            @RequestParam(defaultValue = "10") int rozmiar) {
        return wydarzenieService.filtrujPoTypie(typ, PageRequest.of(strona, rozmiar));
    }

    @GetMapping("/filtruj/lokalizacja")
    public Page<Wydarzenie> filtrujPoLokalizacji(
            @RequestParam String lokalizacja,
            @RequestParam(defaultValue = "0") int strona,
            @RequestParam(defaultValue = "10") int rozmiar) {
        return wydarzenieService.filtrujPoLokalizacji(lokalizacja, PageRequest.of(strona, rozmiar));
    }

    @GetMapping("/filtruj/data")
    public Page<Wydarzenie> filtrujPoDatacie(
            @RequestParam String data,
            @RequestParam(defaultValue = "0") int strona,
            @RequestParam(defaultValue = "10") int rozmiar) {
        return wydarzenieService.filtrujPodacie(LocalDate.parse(data), PageRequest.of(strona, rozmiar));
    }

    @GetMapping("/najblizsze")
    public Optional<Wydarzenie> najblizsze() {
        return wydarzenieService.znajdzNajblizsze();
    }

    @GetMapping("/grupuj")
    public Map<String, List<Wydarzenie>> grupujPoTypie() {
        return wydarzenieService.grupujPoTypie();
    }

    @PostMapping
    public Wydarzenie dodaj(@RequestBody Wydarzenie wydarzenie) {
        return wydarzenieService.zapisz(wydarzenie);
    }

    @DeleteMapping("/{id}")
    public void usun(@PathVariable Long id) {
        wydarzenieService.usun(id);
    }
}
