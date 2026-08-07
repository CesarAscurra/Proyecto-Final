/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.Persona;
import com.example.modelo.User;
import com.example.servicio.CargoServicio;
import com.example.servicio.PersonaServicio;
import com.example.servicio.UsuarioServicio;
import java.time.LocalDate;
import static java.time.temporal.TemporalQueries.localDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio usuServ;
    @Autowired
    private PersonaServicio perServ;
    @Autowired
    private CargoServicio caServ;

    @GetMapping("/crearUsuario")
    public String mostrarFormUsuario( Model model) {
        
        model.addAttribute("cargo", caServ.listarCargo());
        User usuario = new User();
        model.addAttribute("persona", perServ.listarPersonaSinUsuario());
        model.addAttribute("usuario", usuario);
        return "usuario/FormUsuario";
    }

    @PostMapping("/agregadoUsuario")
    public String guardarUsu(@ModelAttribute User usuario, Model model) {
        
        if(!usuario.getClave().equals(usuario.getCclave())){
            model.addAttribute("usuario", usuario);
            model.addAttribute("errorClave", "Las contraseñas no coinciden");
            return "usuario/FormUsuario";        
        }
        
        if(usuServ.existeUsuario(usuario.getUsuario())){
            model.addAttribute("usuario", usuario);
            model.addAttribute("errorClave", "El usuario ya existe");
            return "usuario/FormUsuario";
        }
        
        usuario.setEstado("A");
        usuario.setFechaAlta(LocalDate.now());
        usuServ.guardarUsuario(usuario);
        return "redirect:/";
    }
    
    @GetMapping("/listarUsuario")
    public String listarUsuario(Model model){
        model.addAttribute("user", usuServ.listarUsuarios());
        return "usuario/listarUsuario";
    }
    
    @GetMapping("/{id}/editarUsuario")
    public String editarUsuario(@PathVariable Long id, Model model){
    User usuario = usuServ.buscarUsuario(id);
    model.addAttribute("usuario", usuario);
    model.addAttribute("cargos", caServ.listarCargo());
    return "usuario/editarUsuario"; // tu nuevo HTML
}

@PostMapping("/editarUsuario")
public String guardarEdicion(@ModelAttribute User usuario){
    usuServ.guardarUsuario(usuario); // actualiza el registro
    return "redirect:/listarUsuario";
}

}
