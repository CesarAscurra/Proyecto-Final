/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.repositorio;

import com.example.modelo.Persona;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PersonaRepositorio extends JpaRepository<Persona, Long>{
    List<Persona> findByUsuarioIsNull();
    List<Persona> findByDocumentoContainingOrNombreContainingOrApellidoContainingOrTelefonoContaining(String documento, String nombre, String apellido, String Telefono);
    List<Persona> findByProveedorIsNull();
}
