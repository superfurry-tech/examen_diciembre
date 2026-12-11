package edu.fran.examendic.dto;

import java.time.LocalDate;

public record PrestamoRequestDTO(
        Long usuarioId,
        Long libroId,
        LocalDate fecha,
        Integer dias) {

}
