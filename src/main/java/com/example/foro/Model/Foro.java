package com.example.foro.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Foro")
@Data
public class Foro {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;


    private String title;
    private String message;
    private LocalDate fechaCreacion;


    public Foro(String title, String message) {
        this.title = title;
        this.message = message;
    }
}
