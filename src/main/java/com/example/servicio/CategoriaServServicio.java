/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.CategoriaServicio;
import com.example.repositorio.CategoriaServRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoriaServServicio {
    @Autowired
    private CategoriaServRepositorio cateRepo;
    
    public List<CategoriaServicio> listarCategorias(){
        return cateRepo.findAll();
    }
    
    public void guardarCategoria(CategoriaServicio categoriaServicio){
        cateRepo.save(categoriaServicio);
    }
    
    public CategoriaServicio buscarCategoria(Long id){
        return cateRepo.findById(id).orElse(null);
    }
    
    public void eliminarCategoria(Long id){
        cateRepo.deleteById(id);
    }
}
