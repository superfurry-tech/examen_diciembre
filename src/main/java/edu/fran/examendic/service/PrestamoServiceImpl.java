package edu.fran.examendic.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.fran.examendic.dto.PrestamoResponseDTO;
import edu.fran.examendic.entity.Prestamo;
import edu.fran.examendic.repository.IPrestamoRepository;

@Service 
@Transactional 
public class PrestamoServiceImpl implements IPrestamoService{

    @Autowired 
    private IPrestamoRepository repoPrestamo;

    @Override
    public List<PrestamoResponseDTO> listarPrestamos() {

        List<Prestamo> lPre = repoPrestamo.findAll();
        for (Prestamo prestamo : lPre) {
            PrestamoResponseDTO preResDTO = new  PrestamoResponseDTO(prestamo.getId(), prestamo.getUsuario().getNombre(), prestamo.getLibro().getTitulo(), prestamo.getFecha(), prestamo.getDias());
        }

        List<PrestamoResponseDTO> lPreResDTO = new ArrayList<>();


        return null;
    }
    
}
