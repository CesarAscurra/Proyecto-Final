/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.repositorio;

import com.example.modelo.Permiso;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PermisoRepositorio extends JpaRepository<Permiso, Long>{
    
    Optional<Permiso> findByCodigo(String codigo);
    
}
