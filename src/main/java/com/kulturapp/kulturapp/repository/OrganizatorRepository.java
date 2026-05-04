package com.kulturapp.kulturapp.repository;

import com.kulturapp.kulturapp.model.Organizator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface OrganizatorRepository extends JpaRepository<Organizator, Long> {

    Optional<Organizator> findByEmail(String email);

    @Query("SELECT o FROM Organizator o LEFT JOIN o.wydarzenia w " +
            "GROUP BY o ORDER BY COUNT(w) DESC LIMIT 1")
    Optional<Organizator> findOrganizatorZNajwiecejWydarzeniami();
}