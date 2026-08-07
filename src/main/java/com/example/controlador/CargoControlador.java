/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.Cargo;
import com.example.modelo.Permiso;
import com.example.servicio.CargoServicio;
import com.example.servicio.PermisoServicio;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CargoControlador {
    @Autowired 
    private CargoServicio cargoServ; 
    @Autowired 
    private PermisoServicio permisoServ;

    @GetMapping("/listadoCargos")
    public String listarCargos(Model model) {
        model.addAttribute("cargos", cargoServ.listarCargo());
        return "permiso/listadoCargos";
    }

    @GetMapping("/listadoPermisos")
    public String listadoPermisos (Model model) {
        model.addAttribute("permiso", permisoServ.listarPermisos());
        return "permiso/listadoPermisos";
    }
    
    
    @GetMapping("/{id}/permisos") 
    public String editarCargo(@PathVariable Long id, Model model) { 
        Cargo cargo = cargoServ.buscarCargo(id); 
        List<Permiso> todosPermisos = permisoServ.listarPermisos(); 
        model.addAttribute("cargo", cargo); 
        model.addAttribute("todosPermisos", todosPermisos); 
        return "permiso/formPermisos"; 
    }

    @PostMapping("/{id}/permisoAgregado")
    public String guardarPermisos(@PathVariable Long id,
                                  @RequestParam(required = false) List<Long> permisosSeleccionados) {
        Cargo cargo = cargoServ.buscarCargo(id);
        if (permisosSeleccionados != null) {
            List<Permiso> permisos = permisoServ.listarPermisosID(permisosSeleccionados);
            cargo.setPermisos(permisos);
        } else {
            cargo.setPermisos(List.of()); 
        }
        cargoServ.guardarCargo(cargo); 
        
        return "redirect:/listadoCargos"; 
    }
    
    //Para agregar nuevos permisos
    @GetMapping("/agregarPermiso")
    public String formPermiso(Model model){
        model.addAttribute("permiso", new Permiso());
        return"permiso/nuevoPermiso";
    }
    
    @PostMapping("/permiso/agregado")
    public String guardarNuevoPermiso(@ModelAttribute Permiso permiso, Model model){
        String nombreNormalizado = permiso.getCodigo().toUpperCase().replace(" ", "_");
        permiso.setCodigo(nombreNormalizado);
        
        Optional <Permiso> existente = permisoServ.buscar(nombreNormalizado);
        
        if(existente.isPresent()){
            model.addAttribute("error", "Ya existe un permiso con ese nombre");
            return"per  miso/nuevoPermiso";
        }
        
        permisoServ.guardarPermiso(permiso);
        return"redirect:/inicio";
    }
    
    @GetMapping("/{id}/eliminarPermisos")
    public String eliminarPermiso(@PathVariable Long id){
        permisoServ.eliminarPermiso(id);
        return "redirect:/listadoPermisos";
    }
    
    @GetMapping("/{id}/editarPermisos")
    public String editarPermiso(@PathVariable Long id, Model model){
       
        Permiso permiso = permisoServ.buscarPermiso(id);
        model.addAttribute("permiso", permiso);
        return "permiso/nuevoPermiso";
    }
}

