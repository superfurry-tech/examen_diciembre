package edu.fran.examendic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.fran.examendic.dto.PrestamoResponseDTO;
import edu.fran.examendic.service.IPrestamoService;

@RestController 
@RequestMapping ("(api/prestamos")

public class PrestamoController {

    @Autowired 
    private IPrestamoService servicePrestamo;

    @GetMapping 
    ResponseEntity<List<PrestamoResponseDTO>> listarPrestamos (){

        return null;
    }
    
}
