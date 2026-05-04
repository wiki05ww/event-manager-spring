package com.kulturapp.kulturapp.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Wydarzenie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tytul;
    private String opis;
    private LocalDate data;
    private String lokalizacja;

    @ManyToOne
    @JoinColumn(name = "typ_wydarzenia_id")
    private TypWydarzenia typWydarzenia;

    @ManyToOne
    @JoinColumn(name = "organizator_id")
    private Organizator organizator;

    @ManyToMany
    @JoinTable(
            name = "wydarzenie_uczestnik",
            joinColumns = @JoinColumn(name = "wydarzenie_id"),
            inverseJoinColumns = @JoinColumn(name = "uczestnik_id")
    )
    private List<Uczestnik> uczestnicy = new ArrayList<>();

    public Wydarzenie(String tytul, String opis, LocalDate data,
                      String lokalizacja, TypWydarzenia typWydarzenia,
                      Organizator organizator) {
        this.tytul = tytul;
        this.opis = opis;
        this.data = data;
        this.lokalizacja = lokalizacja;
        this.typWydarzenia = typWydarzenia;
        this.organizator = organizator;
    }
}