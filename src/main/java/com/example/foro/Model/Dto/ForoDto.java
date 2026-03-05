package com.example.foro.Model.Dto;

import java.time.LocalDate;

public record ForoDto (int id, String title, String message, LocalDate fechaCreacion) {

}
