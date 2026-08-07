/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.Sexualidad;
import com.example.repositorio.SexualidadRepositorio;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SexualidadServicio {
    private SexualidadRepositorio seRepo;
    public SexualidadServicio(SexualidadRepositorio seRepo){
        this.seRepo = seRepo;
    }
    
    public void guardarSexo(Sexualidad sexualidad){
        seRepo.save(sexualidad);
    }
    
    public void eliminarSexo(Long id){
        seRepo.deleteById(id);
    }
    
    public List<Sexualidad> listadoSexualidad(){
        return seRepo.findAll();
    }
    
}
