package com.kulturapp.kulturapp.service;

import com.kulturapp.kulturapp.model.Organizator;
import com.kulturapp.kulturapp.repository.OrganizatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class OrganizatorService {

    private OrganizatorRepository organizatorRepository;

    // Wstrzykiwanie przez setter
    @Autowired
    public void setOrganizatorRepository(OrganizatorRepository organizatorRepository) {
        this.organizatorRepository = organizatorRepository;
    }

    public Page<Organizator> pobierzWszystkich(Pageable pageable) {
        return organizatorRepository.findAll(pageable);
    }

    public Optional<Organizator> pobierzPoId(Long id) {
        return organizatorRepository.findById(id);
    }

    public Organizator zapisz(Organizator organizator) {
        return organizatorRepository.save(organizator);
    }

    public void usun(Long id) {
        organizatorRepository.deleteById(id);
    }

    public Optional<Organizator> znajdzPoEmail(String email) {
        return organizatorRepository.findByEmail(email);
    }

    public Optional<Organizator> znajdzNajaktywniejszego() {
        return organizatorRepository.findOrganizatorZNajwiecejWydarzeniami();
    }
}
