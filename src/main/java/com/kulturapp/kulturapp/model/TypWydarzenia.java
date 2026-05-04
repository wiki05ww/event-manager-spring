package com.kulturapp.kulturapp.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class TypWydarzenia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazwa;

    @OneToMany(mappedBy = "typWydarzenia", cascade = CascadeType.ALL)
    private List<Wydarzenie> wydarzenia = new ArrayList<>();

    public TypWydarzenia(String nazwa) {
        this.nazwa = nazwa;
    }
}