/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.Cargo;
import com.example.repositorio.CargoRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CargoServicio {
    @Autowired
    private CargoRepositorio carRepo;
    
    public List<Cargo> listarCargo(){
        return carRepo.findAll();
    }
    
    public Cargo buscarCargo(Long id){
        return carRepo.findById(id).orElse(null);
    }
    
    public void guardarCargo(Cargo cargo){
        carRepo.save(cargo);
    }
}
