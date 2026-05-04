package com.kulturapp.kulturapp.repository;

import com.kulturapp.kulturapp.model.Uczestnik;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UczestnikRepository extends JpaRepository<Uczestnik, Long> {

    Optional<Uczestnik> findByEmail(String email);

    @Query("SELECT u FROM Uczestnik u LEFT JOIN u.wydarzenia w " +
            "GROUP BY u ORDER BY COUNT(w) DESC LIMIT 1")
    Optional<Uczestnik> findUczestnikZNajwiecejWydarzeniami();
}
