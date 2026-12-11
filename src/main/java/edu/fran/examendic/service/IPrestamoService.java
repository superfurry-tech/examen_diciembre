package edu.fran.examendic.service;

import java.util.List;

import edu.fran.examendic.dto.PrestamoResponseDTO;

public interface IPrestamoService {

    List<PrestamoResponseDTO> listarPrestamos ();
    
}
