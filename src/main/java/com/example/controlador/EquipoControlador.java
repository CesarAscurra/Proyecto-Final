/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.Equipo;
import com.example.modelo.Persona;
import com.example.modelo.User;
import com.example.servicio.CatEquipoServicio;
import com.example.servicio.EquipoServicio;
import com.example.servicio.MarcasServicio;
import com.example.servicio.PersonaServicio;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import static java.time.temporal.TemporalQueries.localDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EquipoControlador {

    @Autowired
    private EquipoServicio equiServ;
    @Autowired
    private MarcasServicio marServ;
    @Autowired
    private CatEquipoServicio catEquiServ;
    @Autowired
    private PersonaServicio perServ;

    @GetMapping("/agregar/equipo/{id}")
    public String mostrarFormEquipo(@PathVariable("id") Long idPersona, Model model) {

        model.addAttribute("catEquipo", catEquiServ.listarEquipo());
        model.addAttribute("marcas", marServ.listarMarcas());
        Persona persona = perServ.buscarPersona(idPersona);
        Equipo equipo = new Equipo();
        equipo.setPersona(persona);

        model.addAttribute("equipo", equipo);
        return "equipo/formEquipo";
    }

    @PostMapping("/equipo/agregado")
    public String guardarEquipo(@ModelAttribute Equipo equipo, Model model) {
        equipo.setFechaRegistro(LocalDate.now());
        equiServ.guardarEquipo(equipo);
        return "redirect:/listarEquipo";
    }

    @GetMapping("/listarEquipo")
    public String listarEquipo(HttpSession session, Model model) {
        // Recuperar el usuario de la sesión
        User usuario = (User) session.getAttribute("usuario");

        // Calcular si el usuario tiene el permiso CREAR_OT
        boolean puedeCrearOT = usuario.getCargo().getPermisos()
                .stream()
                .anyMatch(p -> p.getCodigo().equals("CREAR_OT"));

        // Pasar datos al modelo
        model.addAttribute("equipo", equiServ.listarEquipo());
        model.addAttribute("puedeCrearOT", puedeCrearOT);

        return "equipo/listadoEquipo";
    }

    @GetMapping("/listarEquipoPersona/{id}")
    public String listarEqupoPorPerosona(@PathVariable Long id, Model model, HttpSession session) {

        User usuario = (User) session.getAttribute("usuario");

        boolean puedeCrearOT = usuario.getCargo().getPermisos()
                .stream()
                .anyMatch(p -> p.getCodigo().equals("CREAR_OT"));

        Persona persona = perServ.buscarPersona(id);
        List<Equipo> equipo = equiServ.buscarPorPersona(persona.getIdPersona());

        model.addAttribute("persona", persona);
        model.addAttribute("equipo", equipo);
        model.addAttribute("puedeCrearOT", puedeCrearOT);
        
        return "equipo/listadoEquipoPersona";
    }
    
@GetMapping("/{id}/editarEquipo")
public String editarEquipo(@PathVariable Long id, Model model){
    Equipo equipo = equiServ.buscarEquipo(id);
    model.addAttribute("equipo", equipo);
    model.addAttribute("catEquipo", catEquiServ.listarEquipo());
    model.addAttribute("marcas", marServ.listarMarcas());
    return "equipo/editarEquipo";
}

@PostMapping("/equipo/editar")
public String guardarEdicion(@ModelAttribute Equipo equipo){
    equiServ.guardarEquipo(equipo);
    return "redirect:/listarEquipo";
}


}
