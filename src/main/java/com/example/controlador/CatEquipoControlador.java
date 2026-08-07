/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.CatEquipo;
import com.example.servicio.CatEquipoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CatEquipoControlador {
    @Autowired
    private CatEquipoServicio catServ;
    
    @GetMapping("/nuevaCategoriaEquipo")
    public String formCate(Model model){
        model.addAttribute("catEquipo", new CatEquipo());
        return "categoriasEquipo/formCategorias";
    }
    
    @GetMapping("/listadoCategoriaEquipo")
    public String listadoCategoriaEquipo(Model model){
        model.addAttribute("catEquipo", catServ.listarEquipo());
        return "categoriasEquipo/listarCategorias";
    }
    
    @PostMapping("/catEqui/agregado")
    public String agregadoCatEqui(@ModelAttribute CatEquipo catEquipo){
        catServ.guardarCatEquipo(catEquipo);
        return "redirect:/listadoCategoriaEquipo";
    }
    
    @GetMapping("/{id}/editarCatEquipo")
    public String editarCatEquipo(@PathVariable Long id, Model model){
        CatEquipo catEquipo = catServ.buscarPorId(id);
        model.addAttribute("catEquipo", catEquipo);
        return "categoriasEquipo/formCategorias";
    }
    
    @GetMapping("/{id}/eliminarCatEquipo")
    public String eliminarCatEquipo(@PathVariable Long id){
        catServ.eliminarCat(id);
        return "redirect:/listadoCategoriaEquipo";
    }
}
