/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.Barrio;
import com.example.modelo.Ciudad;
import com.example.servicio.BarrioServicio;
import com.example.servicio.CiudadServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class barrioCiudadControlador {
    @Autowired
    private BarrioServicio baServ;
    @Autowired
    private CiudadServicio ciServ;
    
    @GetMapping("/nuevoBarrio")
    public String formBarrio(Model model){
        model.addAttribute("barrios", new Barrio());
        model.addAttribute("ciudades", ciServ.listarCiudad());
        return "barrioCiudad/formBarrios";
    }
    
    @PostMapping("/barrio/agregado")
    public String nuevoBarrio(@ModelAttribute Barrio barrio, @RequestParam("ciudad") Long idCiudad){
        Ciudad ciudad = ciServ.buscarCiudad(idCiudad);
        barrio.setCiudad(ciudad);
        baServ.guardarBarrio(barrio);
        return "redirect:/listadoBarrios";
    }
    
    @GetMapping("/listadoBarrios")
    public String listadoBarrios(Model model){
        model.addAttribute("barrios", baServ.listarBarrio());
        return "barrioCiudad/listarBarrios";
    }
    
    @GetMapping("/{id}/eliminarBarrio")
    public String eliminarBarrio(@PathVariable Long id, Model model){
        baServ.eliminarBarrio(id);
        return "redirect:/listadoBarrios";
    }
    
    @GetMapping("/{id}/editarBarrio")
    public String editarBarrio(@PathVariable Long id, Model model){
        Barrio barrios = baServ.buscarBarrio(id);
        model.addAttribute("barrios", barrios);
        model.addAttribute("ciudades", ciServ.listarCiudad());
        return "barrioCiudad/formBarrios";
    }
    
    // ------- CIUDAD ------ // 
    
    @GetMapping("/nuevaCiudad")
    public String formCiudad(Model model){
        model.addAttribute("ciudades", new Ciudad());
        return "barrioCiudad/formCiudades";
    }
    
    @GetMapping("/listadoCiudades")
    public String listadoCiudades(Model model){
        model.addAttribute("ciudades", ciServ.listarCiudad());
        return "barrioCiudad/listarCiudades";
    }
    
    @PostMapping("/ciudad/agregado")
    public String nuevaCiudad(@ModelAttribute Ciudad ciudades){
        ciServ.guardarCiudad(ciudades);
        return "redirect:/listadoCiudades";
    }
    
     @GetMapping("/{id}/eliminarCiudad")
    public String eliminarCiudad(@PathVariable Long id, Model model){
        ciServ.eliminarCiudad(id);
        return "redirect:/listadoCiudades";
    }
    
    @GetMapping("/{id}/editarCiudad")
    public String editarCiudad (@PathVariable Long id, Model model){
        Ciudad ciudades = ciServ.buscarCiudad(id);
        model.addAttribute("ciudades", ciudades);
        return "barrioCiudad/formCiudades";
    }
}
