package com.kulturapp.kulturapp.repository;

import com.kulturapp.kulturapp.model.Wydarzenie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface WydarzenieRepository extends JpaRepository<Wydarzenie, Long> {

    Page<Wydarzenie> findByTypWydarzeniaNazwa(String nazwa, Pageable pageable);

    Page<Wydarzenie> findByLokalizacja(String lokalizacja, Pageable pageable);

    Page<Wydarzenie> findByData(LocalDate data, Pageable pageable);

    Page<Wydarzenie> findByDataBetween(LocalDate od, LocalDate do_, Pageable pageable);

    @Query("SELECT w FROM Wydarzenie w WHERE w.data >= :dzisiaj " +
            "ORDER BY w.data ASC LIMIT 1")
    Optional<Wydarzenie> findNajblizszеWydarzenie(@Param("dzisiaj") LocalDate dzisiaj);

    Page<Wydarzenie> findByUczestnicyId(Long uczestnikId, Pageable pageable);
}
