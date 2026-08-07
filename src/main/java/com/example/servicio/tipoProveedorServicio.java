/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.tipoProveedor;
import com.example.repositorio.tipoProveRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class tipoProveedorServicio {
   @Autowired
   private tipoProveRepositorio repo;
    
   public void eliminarTipo(Long id){
       repo.deleteById(id);
   }
   
   public void guardarTipo(tipoProveedor tipo){
       repo.save(tipo);
   }
   
   public List<tipoProveedor> listarTipo(){
       return repo.findAll();
   }
   
   public tipoProveedor buscarTipo(Long id){
       return repo.findById(id).orElse(null);
   }
}
