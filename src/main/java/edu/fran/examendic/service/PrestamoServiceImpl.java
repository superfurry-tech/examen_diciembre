package edu.fran.examendic.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.fran.examendic.dto.PrestamoResponseDTO;
import edu.fran.examendic.entity.Prestamo;
import edu.fran.examendic.repository.IPrestamoRepository;

@Service
@Transactional
public class PrestamoServiceImpl implements IPrestamoService {

    @Autowired
    private IPrestamoRepository repoPrestamo;

    @Override
    public List<PrestamoResponseDTO> listarPrestamos() {

        List<Prestamo> lPre = repoPrestamo.findAll();
        List<PrestamoResponseDTO> lPreResDTO = new ArrayList<>();

        for (Prestamo prestamo : lPre) {
            PrestamoResponseDTO preResDTO = new PrestamoResponseDTO(prestamo.getId(), prestamo.getUsuario().getNombre(),
                    prestamo.getLibro().getTitulo(), prestamo.getFecha(), prestamo.getDias());
            lPreResDTO.add(preResDTO);
        }

        return lPreResDTO;
    }

    @Override
    public PrestamoResponseDTO buscarPorId(Long id) {

        Optional<Prestamo> opt = repoPrestamo.findById(id);
        if (opt.isEmpty()) {
            throw new IllegalArgumentException("Préstamo no existe");
        }

        Prestamo pre = opt.get();
        PrestamoResponseDTO preResDTO = new PrestamoResponseDTO(pre.getId(), pre.getUsuario().getNombre(),
                pre.getLibro().getTitulo(), pre.getFecha(), pre.getDias());

        return preResDTO;
    }

}
