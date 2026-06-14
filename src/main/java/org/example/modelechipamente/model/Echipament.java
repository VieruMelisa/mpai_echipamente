package org.example.modelechipamente.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="echipamente")
@NoArgsConstructor
@Getter
@Setter
public class Echipament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nume;
    private String descriere;
    private boolean disponibil;
}
