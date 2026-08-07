/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.CategoriaServicio;
import com.example.servicio.CategoriaServServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CategoriaServicioControlador {
    @Autowired
    private CategoriaServServicio catServ;
    
    @GetMapping("/nuevaCategoriaServicio")
    public String formCatServ(Model model){
        model.addAttribute("categoriaServicio", new CategoriaServicio());
        return "categoriasServicios/formCategoriaServicio";
    }
    
    @GetMapping("/listadoCategoriaServicio")
    public String listadoCategoriaServicio(Model model){
        model.addAttribute("categoriaServicio", catServ.listarCategorias());
        return "categoriasServicios/listarCategoriaServicio";
    }
    
    @PostMapping("/catServicio/agregado")
    public String CatAgregado(@ModelAttribute CategoriaServicio catServicio){
        catServ.guardarCategoria(catServicio);
        return "redirect:/listadoCategoriaServicio";
    }
    
    @GetMapping("/{id}/editarCatServicio")
    public String editarCatServicio(@PathVariable Long id, Model model){
        CategoriaServicio catServicio = catServ.buscarCategoria(id);
        model.addAttribute("categoriaServicio", catServicio);
        return "categoriasServicios/formCategoriaServicio";
    }
    
    @GetMapping("/{id}/eliminarCatServicio")
    public String eliminarServicio(@PathVariable Long id){
        catServ.eliminarCategoria(id);
        return "redirect:/listadoCategoriaServicio";
    }
    
}
