package edu.fran.examendic.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.fran.examendic.dto.PrestamoRequestDTO;
import edu.fran.examendic.dto.PrestamoResponseDTO;
import edu.fran.examendic.entity.Libro;
import edu.fran.examendic.entity.Prestamo;
import edu.fran.examendic.entity.Usuario;
import edu.fran.examendic.repository.ILibroRepository;
import edu.fran.examendic.repository.IPrestamoRepository;
import edu.fran.examendic.repository.IUsuarioRepository;

@Service
@Transactional
public class PrestamoServiceImpl implements IPrestamoService {

    @Autowired
    private IPrestamoRepository repoPrestamo;

    @Autowired
    private ILibroRepository repoLibro;

    @Autowired
    private IUsuarioRepository repoUsuario;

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

    @Override
    public boolean eliminarPrestamo(Long id) {
        if (repoPrestamo.existsById(id)) {
            repoPrestamo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO preReqDTO) {

        Optional<Libro> optLib = repoLibro.findById(preReqDTO.LibroId());
        if (optLib.isEmpty()) {
            throw new IllegalArgumentException("Libro no existe");
        }

        Optional<Usuario> optUsu = repoUsuario.findById(preReqDTO.usuarioId());
        if (optUsu.isEmpty()) {
            throw new IllegalArgumentException("Usuario no existe");
        }

        if (preReqDTO) {
            
        }

        return null;
    }

}
