package com.senai.fia.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalTime;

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
    private LocalTime tempo;

    @Column(name = "piloto_id", unique = true, nullable = false)
    private Integer piloto_id;

    @Column(name = "carro_id")
    private Integer carro_id;
}
