package edu.fran.examendic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fran.examendic.entity.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario, Long>{
    
}
