/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;


import com.example.modelo.proveedores;
import com.example.servicio.PersonaServicio;
import com.example.servicio.proveedoresServicio;
import com.example.servicio.tipoProveedorServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class provTipoControlador {
    @Autowired
    private proveedoresServicio proServ;
    @Autowired
    private tipoProveedorServicio tipoServ;
    @Autowired
    private PersonaServicio perServ;
    
    @GetMapping("/crearProveedor")
    public String formProveedor(Model model){
        model.addAttribute("proveedor", new proveedores());
        model.addAttribute("tipoProveedor", tipoServ.listarTipo());
        model.addAttribute("persona", perServ.listarPersonaSinProveedor());
        return "proveedor/formProveedor";
    }
    
    @GetMapping("/listarProveedor")
    public String listarProveedor(Model model){
        model.addAttribute("proveedor", proServ.listarProveedores());
        return "proveedor/listarProveedor";
    }
    
    @PostMapping("/agregadoProveedor")
    public String guardarProveedor(@ModelAttribute proveedores prov){
        prov.setEstado("A");
        proServ.guardarProveedor(prov);
        return "redirect:/listarProveedor";
    }
    
    @GetMapping("/{id}/editarProveedor")
    public String editarProveedor(@PathVariable Long id, Model model){
        proveedores prov = proServ.buscarProv(id);
        model.addAttribute("proveedor", prov);
        model.addAttribute("tipoProveedor", tipoServ.listarTipo());
        model.addAttribute("persona", perServ.listarPersona());
        return "proveedor/editarProveedor";
    }
    
    @PostMapping("/editadoProveedor")
    public String editado(@ModelAttribute proveedores prov){
        proServ.guardarProveedor(prov);
        return "redirect:/listarProveedor";
    }
}
