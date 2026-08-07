/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.InsumoRepuesto;
import com.example.servicio.InsumoRepuestoServicio;
import com.example.servicio.proveedoresServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class insumoControlador {
    @Autowired
    private InsumoRepuestoServicio insuServ;
    @Autowired
    private proveedoresServicio proServ;
    
    @GetMapping("/nuevoInsumo")
    public String formInsumos(Model model){
        model.addAttribute("insumos", new InsumoRepuesto());
         model.addAttribute("proveedores", proServ.listarProveedores());
        return "insumos/formInsumos";
    }
    
    @GetMapping("/listadoInsumos")
    public String listadoInsumos(Model model){
        model.addAttribute("insumos", insuServ.listarInsumos());
        return "insumos/listarInsumos";
    }
    
    @PostMapping("/insumo/agregado")
    public String guardarInsumo(@ModelAttribute InsumoRepuesto insumo){
        insuServ.guardar(insumo);
        return "redirect:/listadoInsumos";
    }
    
    @GetMapping("/{id}/eliminarInsumo")
    public String eliminarInsumo(@PathVariable Long id){
        insuServ.eliminar(id);
        return "redirect:/listadoInsumos";
    }
    
    @GetMapping("/{id}/editarInsumos")
    public String editarInsumo(@PathVariable Long id, Model model){
        InsumoRepuesto insumo = insuServ.buscarPorId(id);
        model.addAttribute("insumos", insumo);
        model.addAttribute("proveedores", proServ.listarProveedores());
        return "insumos/formInsumos";
    }
}
