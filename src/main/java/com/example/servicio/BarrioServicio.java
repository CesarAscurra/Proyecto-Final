/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.Barrio;
import com.example.repositorio.BarrioRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BarrioServicio {
    @Autowired
    private BarrioRepositorio baRepo;
   
    public void guardarBarrio(Barrio barrio){
        baRepo.save(barrio);
    }
    
    public List<Barrio> listarBarrio(){
        return baRepo.findAll();
    }
    
    public Barrio buscarBarrio(Long id){
        return baRepo.findById(id).orElse(null);
    }
    
    public void eliminarBarrio(Long id){
        baRepo.deleteById(id);
    }
}
