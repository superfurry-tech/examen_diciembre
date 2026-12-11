package edu.fran.examendic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fran.examendic.entity.Prestamo;

public interface IPrestamoRepository extends JpaRepository<Prestamo, Long>{
    List<Prestamo> findByUsuarioId(Long id);
    
}
