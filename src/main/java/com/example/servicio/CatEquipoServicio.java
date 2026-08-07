/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.CatEquipo;
import com.example.repositorio.CatEquipoRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CatEquipoServicio {
    @Autowired
    private CatEquipoRepositorio servEqui;
    
    public List<CatEquipo> listarEquipo(){
        return servEqui.findAll();
    }
    
    public void eliminarCat(Long id){
        servEqui.deleteById(id);
    }
    
    public CatEquipo buscarPorId(Long id) {
        return servEqui.findById(id).orElse(null); 
    }
    
    public void guardarCatEquipo(CatEquipo catEquipo) { 
        servEqui.save(catEquipo); 
    }
}
