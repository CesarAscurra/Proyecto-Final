/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.User;
import com.example.repositorio.UsuarioRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuRepo;

    public void guardarUsuario(User usuario) {
        usuRepo.save(usuario);
    }

    public void eliminarUsuario(Long id) {
        usuRepo.deleteById(id);
    }

    public User buscarUsuario(Long id) {
        return usuRepo.findById(id).orElse(null);
    }

    public List<User> listarUsuarios() {
        return usuRepo.findAll();
    }
    
    public boolean existeUsuario(String usuario) {
        return usuRepo.existsByusuario(usuario);
    }
     
    public User login(String usuario, String clave){
        return usuRepo.findByUsuarioAndClave(usuario, clave).orElse(null);
    }
    
    public List<User> listarTecnicos(){
        return usuRepo.findByCargo_idCargo(1L);
    }
    
}
