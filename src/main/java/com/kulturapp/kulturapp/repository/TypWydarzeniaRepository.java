package com.kulturapp.kulturapp.repository;

import com.kulturapp.kulturapp.model.TypWydarzenia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TypWydarzeniaRepository extends JpaRepository<TypWydarzenia, Long> {

    Optional<TypWydarzenia> findByNazwa(String nazwa);
}