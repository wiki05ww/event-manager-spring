package com.kulturapp.kulturapp.controller;

import com.kulturapp.kulturapp.model.Organizator;
import com.kulturapp.kulturapp.service.OrganizatorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/organizatorzy")
public class OrganizatorController {

    private final OrganizatorService organizatorService;

    public OrganizatorController(OrganizatorService organizatorService) {
        this.organizatorService = organizatorService;
    }

    @GetMapping
    public Page<Organizator> pobierzWszystkich(
            @RequestParam(defaultValue = "0") int strona,
            @RequestParam(defaultValue = "10") int rozmiar) {
        return organizatorService.pobierzWszystkich(PageRequest.of(strona, rozmiar));
    }

    @GetMapping("/{id}")
    public Organizator pobierzPoId(@PathVariable Long id) {
        return organizatorService.pobierzPoId(id)
                .orElseThrow(() -> new RuntimeException("Organizator nie znaleziony"));
    }

    @GetMapping("/najaktywniejszy")
    public Optional<Organizator> najaktywniejszy() {
        return organizatorService.znajdzNajaktywniejszego();
    }

    @PostMapping
    public Organizator dodaj(@RequestBody Organizator organizator) {
        return organizatorService.zapisz(organizator);
    }

    @DeleteMapping("/{id}")
    public void usun(@PathVariable Long id) {
        organizatorService.usun(id);
    }
}
