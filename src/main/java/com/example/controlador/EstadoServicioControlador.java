/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.EstadosServicio;
import com.example.servicio.EstadosServServicios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EstadoServicioControlador {
    @Autowired
    private EstadosServServicios estServ;
    
    @GetMapping("/nuevoEstadoServicio")
    public String formuEstados(Model model){
        model.addAttribute("estadosServicio", new EstadosServicio ());
        return "estadosServicios/formEstados";
    }
    
    @GetMapping("/listadoEstadoServicio")
    public String listadoEstadoSErvicio(Model model){
        model.addAttribute("estadosServicio", estServ.listarEstados());
        return "estadosServicios/listarEstados";
    }
    
    @PostMapping("/estado/agregado")
    public String agregarEstado(@ModelAttribute EstadosServicio estadosServicio){
        estServ.guardarEstados(estadosServicio);
        return "redirect:/listadoEstadoServicio";
    }
    
    @GetMapping("/{id}/editarEstado")
    public String editarMarca(@PathVariable Long id, Model model){
        EstadosServicio estadosServicio2 = estServ.buscarPorID(id);
        model.addAttribute("estadosServicio", estadosServicio2);
        return "estadosServicios/formEstados";
    }
    
    @GetMapping("/{id}/eliminarEstado")
    public String eliminarMarca(@PathVariable Long id){
        estServ.eliminarEstados(id);
        return "redirect:/listadoEstadoServicio";
    }
}
