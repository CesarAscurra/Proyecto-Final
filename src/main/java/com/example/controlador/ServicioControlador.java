/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.Servicios;
import com.example.servicio.CategoriaServServicio;
import com.example.servicio.ServiciosServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ServicioControlador {
    @Autowired
    private ServiciosServicio seServ;
    @Autowired
    private CategoriaServServicio catServ;
    
    @GetMapping("/nuevoServicio")
    public String formServicios(Model model){
        model.addAttribute("servicio", new Servicios());
        model.addAttribute("categoriaServicio", catServ.listarCategorias());
        return "servicio/formServicios";
    }
    
    @GetMapping("/listadoServicio")
    public String listadoServicio(Model model){
        model.addAttribute("servicio", seServ.listarServicios());
        return "servicio/listarServicios";
    }
    
    @PostMapping("/serv/agregado")
    public String agregarServicio(@ModelAttribute Servicios servicio){
        seServ.guardarServ(servicio);
        return "redirect:/listadoServicio";
    }
    
    @GetMapping("/{id}/editarServicio")
    public String editarServ(@PathVariable Long id, Model model){
        Servicios serv = seServ.buscarServ(id);
        model.addAttribute("categoriaServicio", catServ.listarCategorias());
        model.addAttribute("servicio", serv);
        return "servicio/formServicios";
    }
    
    @GetMapping("/{id}/eliminarServicio")
    public String eliminarServ(@PathVariable Long id){
        seServ.eliminarServ(id);
        return "redirect:/listadoServicio";
    }
}
