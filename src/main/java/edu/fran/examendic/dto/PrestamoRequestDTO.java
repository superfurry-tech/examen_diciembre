package edu.fran.examendic.dto;

import java.time.LocalDate;

public record PrestamoRequestDTO(
        Long usuarioId,
        Long LibroId,
        LocalDate fecha,
        Integer dias) {

}
