package edu.fran.examendic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.fran.examendic.dto.PrestamoRequestDTO;
import edu.fran.examendic.dto.PrestamoResponseDTO;
import edu.fran.examendic.service.IPrestamoService;

@RestController
@RequestMapping("api/prestamos")

public class PrestamoController {

    @Autowired
    private IPrestamoService servicePrestamo;

    @GetMapping
    ResponseEntity<List<PrestamoResponseDTO>> listarPrestamos() {

        List<PrestamoResponseDTO> lPreResDTO = servicePrestamo.listarPrestamos();

        return ResponseEntity.ok(lPreResDTO);
    }

    @GetMapping("/{id}")
    ResponseEntity<PrestamoResponseDTO> buscarPorId(@PathVariable Long id) {

        try {
            PrestamoResponseDTO preResDTO = servicePrestamo.buscarPorId(id);
            return ResponseEntity.ok(preResDTO);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> eliminarPrestamo(@PathVariable Long id) {

        if (servicePrestamo.eliminarPrestamo(id)) {
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(404).build();
    }

    @PostMapping
    ResponseEntity<PrestamoResponseDTO> crearPrestamo(@RequestBody PrestamoRequestDTO preReqDTO) {

        try {
            PrestamoResponseDTO preResDTO = servicePrestamo.crearPrestamo(preReqDTO);
            return ResponseEntity.status(201).body(preResDTO);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(400).build();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(404).build();
        }
    }

    @GetMapping("/buscar/{id}")
    ResponseEntity<List<PrestamoResponseDTO>> buscarPrestamosUsuario(@PathVariable Long id) {

        try {
            List<PrestamoResponseDTO> lPreResDTO = servicePrestamo.buscarPrestamosUsuario(id);
            return ResponseEntity.status(200).body(lPreResDTO);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(404).build();
        }
    }

}
