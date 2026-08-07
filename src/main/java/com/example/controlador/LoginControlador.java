/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.User;
import com.example.servicio.UsuarioServicio;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginControlador {

    @Autowired
    public UsuarioServicio usuServ;

    @GetMapping("/")
    public String mostrarInicio(Model model) {
        model.addAttribute("usuario", new User());
        return "login";
    }

    @PostMapping("/iniciado")
    public String procesarLogin(@ModelAttribute User usuario,
            Model model,
            HttpSession session) {

        User autenticado = usuServ.login(
                usuario.getUsuario(),
                usuario.getClave()
        );

        if (autenticado != null) {
            session.setAttribute("usuario", autenticado);
            return "redirect:/inicio";
        }

        model.addAttribute("errorClave", "Usuario o contraseña incorrectos");
        model.addAttribute("usuario", usuario);
        return "login";
    }

    @GetMapping("/inicio")
    public String inicio(HttpSession session, Model model) {
        User usuario = (User) session.getAttribute("usuario");


        List<String> permisos = usuario.getCargo().getPermisos()
                .stream()
                .map(p -> p.getCodigo())
                .collect(Collectors.toList());

        // Personas
        boolean puedeRegistrarPersona = permisos.contains("REGISTRAR_PERSONA");
        boolean puedeCrearUsuario = permisos.contains("CREAR_USUARIO");
        boolean mostrarGestionPersonas = puedeRegistrarPersona || puedeCrearUsuario;

        // Equipos
        boolean puedeRegistrarEquipo = permisos.contains("REGISTRAR_EQUIPO");
        boolean puedeListarEquipo = permisos.contains("LISTAR_EQUIPO");
        boolean mostrarGestionEquipos = puedeRegistrarEquipo || puedeListarEquipo;

        // OT
        boolean puedeCrearOT = permisos.contains("CREAR_OT");
        boolean puedeVerOT = permisos.contains("VER_OT");
        boolean puedeEditarOT = permisos.contains("EDITAR_OT");
        boolean puedeCerrarOT = permisos.contains("CERRAR_OT");
        boolean mostrarGestionOT = puedeCrearOT || puedeVerOT || puedeEditarOT || puedeCerrarOT;

        // Flags adicionales según rol
        String rol = usuario.getCargo().getDescriCargo();
        boolean puedeVerOTTecnico = rol.equalsIgnoreCase("Tecnico") || rol.equalsIgnoreCase("Admin");
        boolean puedeVerOTCajero = rol.equalsIgnoreCase("Cajero") || rol.equalsIgnoreCase("Admin");

        // Pasar flags al modelo
        model.addAttribute("usuario", usuario);
        model.addAttribute("puedeRegistrarPersona", puedeRegistrarPersona);
        model.addAttribute("puedeCrearUsuario", puedeCrearUsuario);
        model.addAttribute("mostrarGestionPersonas", mostrarGestionPersonas);

        model.addAttribute("puedeRegistrarEquipo", puedeRegistrarEquipo);
        model.addAttribute("puedeListarEquipo", puedeListarEquipo);
        model.addAttribute("mostrarGestionEquipos", mostrarGestionEquipos);

        model.addAttribute("puedeCrearOT", puedeCrearOT);
        model.addAttribute("puedeVerOT", puedeVerOT);
        model.addAttribute("puedeEditarOT", puedeEditarOT);
        model.addAttribute("puedeCerrarOT", puedeCerrarOT);
        model.addAttribute("mostrarGestionOT", mostrarGestionOT);

        // Nuevos flags para menú
        model.addAttribute("puedeVerOTTecnico", puedeVerOTTecnico);
        model.addAttribute("puedeVerOTCajero", puedeVerOTCajero);

        return "inicio2";
    }

    @GetMapping("/login")
    public String mostrarLogin(Model model) {
        model.addAttribute("usuario", new User());
        return "login";
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession sesion) {
        sesion.invalidate();
        return "redirect:/login";
    }

}
