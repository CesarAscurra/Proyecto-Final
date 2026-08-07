/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.repositorio;

import com.example.modelo.CategoriaServicio;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoriaServRepositorio extends JpaRepository<CategoriaServicio, Long>{
    
}
