package com.senai.fia.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Table
@Entity(name = "tempodevolta")
public class TempoDeVolta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tempo", nullable = false)
    private Timestamp tempo;

    @Column(name = "pista", nullable = false)
    private String pista;

    @Column(name = "piloto_id", unique = true, nullable = false)
    private Integer piloto_id;

    @Column(name = "carro_id")
    private Integer carro_id;
}
