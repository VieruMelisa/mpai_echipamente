package org.example.modelechipamente.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name="cereri")
@NoArgsConstructor
@Getter
@Setter
public class Cerere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String data;
    @ManyToOne
    @JoinColumn(name="client_id")
    private Client client;
    @ManyToOne
    @JoinColumn(name="echipament_id")
    private Echipament echipament;
    @Enumerated(EnumType.STRING)
    private StareCerere stare;
}
