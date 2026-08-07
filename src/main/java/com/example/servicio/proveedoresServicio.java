/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.proveedores;
import com.example.repositorio.proveedorRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class proveedoresServicio {
    @Autowired
    private proveedorRepositorio proRepo;
    
    public void eliminarProveedor(Long id){
        proRepo.deleteById(id);
    }
    
    public void guardarProveedor(proveedores prov){
        proRepo.save(prov);
    }
    
    public List<proveedores> listarProveedores(){
        return proRepo.findAll();
    }
    
    public proveedores buscarProv(Long id){
        return proRepo.findById(id).orElse(null);
    }
    
}
