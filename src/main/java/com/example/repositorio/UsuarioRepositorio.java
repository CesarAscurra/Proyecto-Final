/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.repositorio;

import com.example.modelo.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepositorio extends JpaRepository<User, Long>{
    boolean existsByPersonaIdPersona(Long idPersona);
    User findByPersonaIdPersona(Long idPersona);
    boolean existsByusuario(String usuario);
    Optional<User> findByUsuarioAndClave(String usuario, String clave);
    
    List<User> findByCargo_idCargo(Long idCargo);
    
}
