package com.example.controlador;

import com.example.modelo.Persona;
import com.example.modelo.Sexualidad;
import com.example.modelo.User;
import com.example.servicio.BarrioServicio;
import com.example.servicio.CiudadServicio;
import com.example.servicio.EquipoServicio;
import com.example.servicio.PersonaServicio;
import com.example.servicio.SexualidadServicio;
import com.example.servicio.UsuarioServicio;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PersonaControlador {

    @Autowired
    private PersonaServicio perServ;
    @Autowired
    private SexualidadServicio seServ;
    @Autowired
    private CiudadServicio ciServ;
    @Autowired
    private BarrioServicio baServ;
    @Autowired
    private UsuarioServicio usuServ;
    @Autowired
    private EquipoServicio equiServ;

    //Persona
    @GetMapping("/agregarPersona")
    public String mostrarFormPersona( Model model) {
  
        
        model.addAttribute("persona", new Persona());
        model.addAttribute("sexualidad", seServ.listadoSexualidad());
        model.addAttribute("ciudad", ciServ.listarCiudad());
        model.addAttribute("barrio", baServ.listarBarrio());
        return "persona/FormPersona";
    }

    @PostMapping("/agregado")
    public String guardarPersona(@ModelAttribute Persona persona, Model model) {
        perServ.guardarPersona(persona);
        return "redirect:/listaPers";
    }

    //crear listar personas
    @GetMapping("/listaPers")
    public String listarPersona(Model model) {
        
        model.addAttribute("persona", perServ.listarPersona());
        model.addAttribute("usuariosMap", usuServ.listarUsuarios()
                .stream()
                .collect(Collectors.toMap(u -> u.getPersona().getIdPersona(), u -> true)));

        return "persona/listadoPersona";
    }


    @GetMapping("/{id}/eliminarPersona")
    public String eliminarPersona(@PathVariable Long id, Model model){
       perServ.eliminarPersona(id);
       return "redirect:/listaPers"; 
    }
    
    //crear editar personas
    @GetMapping("/editar/{id}")
    public String editarPersona(@PathVariable Long id, Model model) {
        Persona persona = perServ.buscarPersona(id);
        model.addAttribute("persona", persona);
        model.addAttribute("sexualidad", seServ.listadoSexualidad());
        model.addAttribute("ciudad", ciServ.listarCiudad());
        model.addAttribute("barrio", baServ.listarBarrio());
        return "persona/FormPersona";
    }
    
@GetMapping("/persona/buscar")
public String buscarPersona(
        @RequestParam(required = false) String dato,
        Model model) {

    if (dato != null && !dato.isBlank()) {
        List<Persona> personas = perServ.buscarFiltro(dato);

        if (personas.isEmpty()) {
            model.addAttribute("sinResultado", true);
        } else {
            // 👇 acá marcamos el flag
            personas.forEach(p -> {
                boolean tieneEquipos = !equiServ.buscarPorPersona(p.getIdPersona()).isEmpty();
                p.setTieneEquipos(tieneEquipos);
            });

            model.addAttribute("persona", personas);
        }
    }

    return "persona/buscarPersona";
}





}
