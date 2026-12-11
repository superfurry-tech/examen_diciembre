package edu.fran.examendic.service;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;

import edu.fran.examendic.dto.PrestamoResponseDTO;

public interface IPrestamoService {

    List<PrestamoResponseDTO> listarPrestamos();

    PrestamoResponseDTO buscarPorId(@PathVariable Long id);

}
