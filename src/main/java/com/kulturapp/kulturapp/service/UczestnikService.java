package com.kulturapp.kulturapp.service;
import com.kulturapp.kulturapp.model.Uczestnik;
import com.kulturapp.kulturapp.model.Wydarzenie;
import com.kulturapp.kulturapp.repository.UczestnikRepository;
import com.kulturapp.kulturapp.repository.WydarzenieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UczestnikService {

    // Wstrzykiwanie przez pole @Autowired
    @Autowired
    private UczestnikRepository uczestnikRepository;

    @Autowired
    private WydarzenieRepository wydarzenieRepository;

    public Page<Uczestnik> pobierzWszystkich(Pageable pageable) {
        return uczestnikRepository.findAll(pageable);
    }

    public Optional<Uczestnik> pobierzPoId(Long id) {
        return uczestnikRepository.findById(id);
    }

    public Uczestnik zapisz(Uczestnik uczestnik) {
        return uczestnikRepository.save(uczestnik);
    }

    public void usun(Long id) {
        uczestnikRepository.deleteById(id);
    }

    public Optional<Uczestnik> znajdzPoEmail(String email) {
        return uczestnikRepository.findByEmail(email);
    }

    public Optional<Uczestnik> znajdzNajaktywniejszego() {
        return uczestnikRepository.findUczestnikZNajwiecejWydarzeniami();
    }

    public Uczestnik zapiszNaWydarzenie(Long uczestnikId, Long wydarzenieId) {
        Uczestnik uczestnik = uczestnikRepository.findById(uczestnikId)
                .orElseThrow(() -> new RuntimeException("Uczestnik nie znaleziony"));
        Wydarzenie wydarzenie = wydarzenieRepository.findById(wydarzenieId)
                .orElseThrow(() -> new RuntimeException("Wydarzenie nie znalezione"));

        wydarzenie.getUczestnicy().add(uczestnik);
        wydarzenieRepository.save(wydarzenie);
        return uczestnik;
    }
}