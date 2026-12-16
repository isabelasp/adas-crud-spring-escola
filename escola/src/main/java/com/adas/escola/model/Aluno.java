package com.adas.escola.model;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Anotações: Builder e Data são da biblioteca Lombok
@Builder
@NoArgsConstructor @AllArgsConstructor
@Data
@Entity
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(nullable = false) // NOT NULL no banco de dados
    private String name;

    private boolean status;

    @Column()
    private Integer age;

    private Double average;

}
