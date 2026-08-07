/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.EstadosServicio;
import com.example.repositorio.EstadosServRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EstadosServServicios {
    @Autowired
    private EstadosServRepositorio estServ;
    
    public List<EstadosServicio> listarEstados(){
        return estServ.findAll();
    }
    
    public EstadosServicio buscarPorID(Long id){
        return estServ.findById(id).orElse(null);
    }
    
    public void guardarEstados(EstadosServicio estadosServicio){
        estServ.save(estadosServicio);
    }
    
    public void eliminarEstados(Long id){
        estServ.deleteById(id);
    }
}
