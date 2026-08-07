/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.Prioridades;
import com.example.servicio.PrioridadServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PrioridadControlador {
    @Autowired
    public PrioridadServicio prioServ;
    
    @GetMapping("/nuevaPrioridad")
    public String formPrioridad(Model model){
        model.addAttribute("prioridades", new Prioridades());
        return "prioridades/formPrioridad";
    }
    
    @GetMapping("/listadoPrioridad")
    public String listadoPrioridad(Model model){
        model.addAttribute("prioridades", prioServ.listarPrioridad());
        return "prioridades/listarPrioridades";
    }
    
    @PostMapping("/prioridad/agregado")
    public String prioriAgregado(@ModelAttribute Prioridades prioridades){
       prioServ.guardarPrioridad(prioridades);
       return "redirect:/listadoPrioridad";
    }
    
    @GetMapping("/{id}/editarPrioridad")
    public String editarPriori(@PathVariable Long id, Model model){
        Prioridades prioridades = prioServ.buscarPorID(id);
        model.addAttribute("prioridades", prioridades);
        return "prioridades/formPrioridad";
    }
    
    @GetMapping("/{id}/eliminarPrioridad")
    public String eliminarPriori(@PathVariable Long id){
        prioServ.eliminarPrioridad(id);
        return "redirect:/listadoPrioridad";
    }
}
