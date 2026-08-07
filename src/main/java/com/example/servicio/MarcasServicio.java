/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.Marcas;
import com.example.repositorio.MarcasRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MarcasServicio {
    @Autowired
    private MarcasRepositorio marRepo;
    
    public List<Marcas> listarMarcas(){
        return marRepo.findAll();
    }
    
    public void guardarMarcas(Marcas marcas){
        marRepo.save(marcas);
    }
    
    
    public Marcas buscarMarcas(Long id){
        return marRepo.findById(id).orElse(null);
    }
    
    public void eliminarMarcas(Long id){
        marRepo.deleteById(id);
    }
}
