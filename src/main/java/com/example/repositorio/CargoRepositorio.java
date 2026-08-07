/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.repositorio;

import com.example.modelo.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CargoRepositorio extends JpaRepository<Cargo, Long>{
    
}
