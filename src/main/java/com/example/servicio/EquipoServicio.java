/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.Equipo;
import com.example.repositorio.EquipoRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EquipoServicio {
    @Autowired
    private EquipoRepositorio equiRepo;
    
    public void guardarEquipo(Equipo equipo){
        equiRepo.save(equipo);
    }
    
    public List<Equipo> listarEquipo(){
        return equiRepo.findAll();
    }
    
    public Equipo buscarEquipo(Long id){
        return equiRepo.findById(id).orElse(null);
    }
    
    public List<Equipo> buscarPorPersona(Long id){
        return equiRepo.findByPersona_idPersona(id);
    }
}
