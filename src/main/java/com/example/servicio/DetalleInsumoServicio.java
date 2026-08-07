/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.DetalleInsumo;
import com.example.repositorio.DetalleInsumoRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleInsumoServicio {
    @Autowired
    private DetalleInsumoRepositorio detalleRepo;

    public List<DetalleInsumo> listarDetalles() {
        return detalleRepo.findAll();
    }

    public DetalleInsumo buscarPorId(Long id) {
        return detalleRepo.findById(id).orElse(null);
    }

    public void guardar(DetalleInsumo detalle) {
        detalleRepo.save(detalle);
    }

    public void eliminar(Long id) {
        detalleRepo.deleteById(id);
    }
}
