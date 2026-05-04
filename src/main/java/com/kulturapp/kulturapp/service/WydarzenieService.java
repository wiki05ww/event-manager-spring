package com.kulturapp.kulturapp.service;

import com.kulturapp.kulturapp.model.Wydarzenie;
import com.kulturapp.kulturapp.repository.WydarzenieRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class WydarzenieService {

    private final WydarzenieRepository wydarzenieRepository;

    // Wstrzykiwanie przez konstruktor
    public WydarzenieService(WydarzenieRepository wydarzenieRepository) {
        this.wydarzenieRepository = wydarzenieRepository;
    }

    public Page<Wydarzenie> pobierzWszystkie(Pageable pageable) {
        return wydarzenieRepository.findAll(pageable);
    }

    public Optional<Wydarzenie> pobierzPoId(Long id) {
        return wydarzenieRepository.findById(id);
    }

    public Wydarzenie zapisz(Wydarzenie wydarzenie) {
        return wydarzenieRepository.save(wydarzenie);
    }

    public void usun(Long id) {
        wydarzenieRepository.deleteById(id);
    }

    public Page<Wydarzenie> filtrujPoTypie(String typ, Pageable pageable) {
        return wydarzenieRepository.findByTypWydarzeniaNazwa(typ, pageable);
    }

    public Page<Wydarzenie> filtrujPoLokalizacji(String lokalizacja, Pageable pageable) {
        return wydarzenieRepository.findByLokalizacja(lokalizacja, pageable);
    }

    public Page<Wydarzenie> filtrujPodacie(LocalDate data, Pageable pageable) {
        return wydarzenieRepository.findByData(data, pageable);
    }

    public Optional<Wydarzenie> znajdzNajblizsze() {
        return wydarzenieRepository.findNajblizszеWydarzenie(LocalDate.now());
    }

    public Map<String, List<Wydarzenie>> grupujPoTypie() {
        return wydarzenieRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        w -> w.getTypWydarzenia().getNazwa()
                ));
    }

    public Page<Wydarzenie> pobierzWydarzeniаUczestnika(Long uczestnikId, Pageable pageable) {
        return wydarzenieRepository.findByUczestnicyId(uczestnikId, pageable);
    }
}
