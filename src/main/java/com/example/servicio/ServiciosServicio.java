/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.Servicios;
import com.example.repositorio.ServiciosRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
public class ServiciosServicio {
    @Autowired
    private ServiciosRepositorio servRepo;
    
    public void guardarServ(Servicios servicios){
        servRepo.save(servicios);
    }
    
    public void eliminarServ(Long id){
        servRepo.deleteById(id);
    }
    
    public List<Servicios> listarServicios(){
        return servRepo.findAll();
    }
    
    public Servicios buscarServ(Long id){
        return servRepo.findById(id).orElse(null);
    }
}
