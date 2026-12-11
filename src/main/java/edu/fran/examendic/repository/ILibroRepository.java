package edu.fran.examendic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fran.examendic.entity.Libro;

public interface ILibroRepository extends JpaRepository<Libro, Long>{
    
}
