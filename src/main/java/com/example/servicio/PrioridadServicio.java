/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.Prioridades;
import com.example.repositorio.PrioridadRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PrioridadServicio {
    @Autowired
    private PrioridadRepositorio prioRepo;
    
    public List<Prioridades> listarPrioridad(){
        return prioRepo.findAll();
    }
    
    public Prioridades buscarPorID(Long id){
        return prioRepo.findById(id).orElse(null);
    }
    
    public void guardarPrioridad(Prioridades prioridades){
        prioRepo.save(prioridades);
    }
    
    public void eliminarPrioridad(Long id){
        prioRepo.deleteById(id);
    }
}
