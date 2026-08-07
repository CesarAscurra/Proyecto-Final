/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.InsumoRepuesto;
import com.example.repositorio.InsumoRepuestoRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InsumoRepuestoServicio {
    @Autowired
    private InsumoRepuestoRepositorio insumoRepo;

    public List<InsumoRepuesto> listarInsumos() {
        return insumoRepo.findAll();
    }

    public InsumoRepuesto buscarPorId(Long id) {
        return insumoRepo.findById(id).orElse(null);
    }

    public void guardar(InsumoRepuesto insumo) {
        insumoRepo.save(insumo);
    }

    public void eliminar(Long id) {
        insumoRepo.deleteById(id);
    }
    
    public void disminuirStock(Long idInsumo, int cantidad) {
        InsumoRepuesto insumo = buscarPorId(idInsumo);
        if (insumo != null) {
            int nuevoStock = insumo.getStock() - cantidad;
            if (nuevoStock < 0) {
                throw new IllegalStateException("Stock insuficiente para " + insumo.getNombre());
            }
            insumo.setStock(nuevoStock);
            insumoRepo.save(insumo);
        }
    }
    
}
