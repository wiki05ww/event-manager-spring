package com.kulturapp.kulturapp;

import com.kulturapp.kulturapp.model.*;
import com.kulturapp.kulturapp.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final WydarzenieRepository wydarzenieRepository;
    private final OrganizatorRepository organizatorRepository;
    private final UczestnikRepository uczestnikRepository;
    private final TypWydarzeniaRepository typWydarzeniaRepository;

    public DataInitializer(WydarzenieRepository wydarzenieRepository,
                           OrganizatorRepository organizatorRepository,
                           UczestnikRepository uczestnikRepository,
                           TypWydarzeniaRepository typWydarzeniaRepository) {
        this.wydarzenieRepository = wydarzenieRepository;
        this.organizatorRepository = organizatorRepository;
        this.uczestnikRepository = uczestnikRepository;
        this.typWydarzeniaRepository = typWydarzeniaRepository;
    }

    @Override
    public void run(String... args) {

        // Typy wydarzeń
        TypWydarzenia koncert = typWydarzeniaRepository.save(new TypWydarzenia("koncert"));
        TypWydarzenia wystawa = typWydarzeniaRepository.save(new TypWydarzenia("wystawa"));
        TypWydarzenia spektakl = typWydarzeniaRepository.save(new TypWydarzenia("spektakl"));

        // Organizatorzy
        Organizator org1 = organizatorRepository.save(new Organizator("Anna", "Kowalska", "anna@email.com"));
        Organizator org2 = organizatorRepository.save(new Organizator("Jan", "Nowak", "jan@email.com"));

        // Uczestnicy
        Uczestnik u1 = uczestnikRepository.save(new Uczestnik("Piotr", "Wiśniewski", "piotr@email.com"));
        Uczestnik u2 = uczestnikRepository.save(new Uczestnik("Maria", "Wójcik", "maria@email.com"));
        Uczestnik u3 = uczestnikRepository.save(new Uczestnik("Tomasz", "Kowalski", "tomasz@email.com"));

        // Wydarzenia
        Wydarzenie w1 = new Wydarzenie("Koncert Chopina", "Wieczór z muzyką Chopina",
                LocalDate.of(2025, 6, 15), "Warszawa", koncert, org1);
        w1.getUczestnicy().add(u1);
        w1.getUczestnicy().add(u2);
        wydarzenieRepository.save(w1);

        Wydarzenie w2 = new Wydarzenie("Wystawa Malarska", "Nowoczesna sztuka polska",
                LocalDate.of(2025, 7, 20), "Kraków", wystawa, org1);
        w2.getUczestnicy().add(u2);
        wydarzenieRepository.save(w2);

        Wydarzenie w3 = new Wydarzenie("Hamlet", "Sztuka Szekspira",
                LocalDate.of(2025, 8, 10), "Gdańsk", spektakl, org2);
        w3.getUczestnicy().add(u1);
        w3.getUczestnicy().add(u3);
        wydarzenieRepository.save(w3);

        Wydarzenie w4 = new Wydarzenie("Jazz Night", "Wieczór jazzowy",
                LocalDate.of(2025, 9, 5), "Warszawa", koncert, org2);
        w4.getUczestnicy().add(u3);
        wydarzenieRepository.save(w4);

        System.out.println("✅ Dane testowe załadowane pomyślnie!");
    }
}
