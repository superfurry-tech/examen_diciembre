package edu.fran.examendic.service;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;

import edu.fran.examendic.dto.PrestamoRequestDTO;
import edu.fran.examendic.dto.PrestamoResponseDTO;

public interface IPrestamoService {

    List<PrestamoResponseDTO> listarPrestamos();

    PrestamoResponseDTO buscarPorId(Long id);

    boolean eliminarPrestamo(Long id);

    PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO preReqDTO);

    List<PrestamoResponseDTO> buscarPrestamosUsuario(Long id);

}
