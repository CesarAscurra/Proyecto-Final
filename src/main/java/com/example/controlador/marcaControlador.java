/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.Marcas;
import com.example.servicio.MarcasServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class marcaControlador {
    @Autowired
    public MarcasServicio maServ;
    
    @GetMapping("/nuevaMarca")
    public String formMarcas(Model model){
        model.addAttribute("marca", new Marcas());
        return "marcas/formMarcas";
    }
    
    @GetMapping("/listadoMarcas")
    public String listadoMarcas(Model model){
        model.addAttribute("marca", maServ.listarMarcas());
        return "marcas/listarMarcas";
    }
    
    @PostMapping("/marca/agregado")
    public String marcaAgregada(@ModelAttribute Marcas marca2){
        maServ.guardarMarcas(marca2);
        return "redirect:/listadoMarcas";
    }
    
    @GetMapping("/{id}/eliminarMarca")
    public String eliminarMarca(@PathVariable Long id){
        maServ.eliminarMarcas(id);
        return "redirect:/listadoMarcas";
    }
    
    @GetMapping("/{id}/editarMarca")
    public String editarMarca(@PathVariable Long id, Model model){
        Marcas marca2 = maServ.buscarMarcas(id);
        model.addAttribute("marca", marca2);
        return "marcas/formMarcas";
    }
    
}
