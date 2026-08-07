/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import com.example.modelo.Sexualidad;
import com.example.servicio.SexualidadServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SexualidadControlador {

    @Autowired
    private SexualidadServicio seServ;

    //SEXUALIDAD
    @GetMapping("/agregarSex")
    public String mostrarFormSexua(Model model) {
        model.addAttribute("sexualidad", new Sexualidad());
        return "sexualidad/FormSexualidad";
    }

    @PostMapping("/agregadoSex")
    public String guardarSexualidad(@ModelAttribute Sexualidad sexualidad, Model model) {
        seServ.guardarSexo(sexualidad);
        return "redirect:/";
    }

}
