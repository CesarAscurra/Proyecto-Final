/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.Permiso;
import com.example.repositorio.PermisoRepositorio;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PermisoServicio {
    @Autowired
    private PermisoRepositorio perRepo;
    
    public List<Permiso> listarPermisos(){
        return perRepo.findAll();
    }
    
    public List<Permiso> listarPermisosID(List<Long> id){
        return perRepo.findAllById(id);
    }
    
    public void guardarPermiso(Permiso permiso){
       perRepo.save(permiso);
    }
    
    public Optional<Permiso> buscar(String nombre){
        return perRepo.findByCodigo(nombre);
    }
    
    public void eliminarPermiso(Long id){
        perRepo.deleteById(id);
    }
    
    public Permiso buscarPermiso(Long id){
        return perRepo.findById(id).orElse(null);
    }
    
}
