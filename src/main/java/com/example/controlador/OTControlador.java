/*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controlador;

import org.thymeleaf.TemplateEngine;
import com.example.modelo.DetalleInsumo;
import com.example.modelo.DetalleOT;
import com.example.modelo.Equipo;
import com.example.modelo.EstadosServicio;
import com.example.modelo.InsumoRepuesto;
import com.example.modelo.OT;
import com.example.modelo.Prioridades;
import com.example.modelo.Servicios;
import com.example.modelo.User;
import com.example.servicio.CategoriaServServicio;
import com.example.servicio.EquipoServicio;
import com.example.servicio.EstadosServServicios;
import com.example.servicio.InsumoRepuestoServicio;
import com.example.servicio.OTServicio;
import com.example.servicio.ObservacionOTServicio;
import com.example.servicio.PersonaServicio;
import com.example.servicio.PrioridadServicio;
import com.example.servicio.ServiciosServicio;
import com.example.servicio.UsuarioServicio;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.OutputStream;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.xhtmlrenderer.pdf.ITextRenderer;

@Controller
public class OTControlador {

    @Autowired
    private OTServicio otServ;
    @Autowired
    private UsuarioServicio usuServ;
    @Autowired
    private PrioridadServicio priServ;
    @Autowired
    private EstadosServServicios estServ;
    @Autowired
    private EquipoServicio equiServ;
    @Autowired
    private ServiciosServicio seServ;
    @Autowired
    private CategoriaServServicio cateServ;
    @Autowired
    private PersonaServicio peServ;
    @Autowired
    private InsumoRepuestoServicio insumoServ;
    @Autowired
    private ObservacionOTServicio obsServ;
    @Autowired
    private SpringTemplateEngine templateEngine;

    // Listado específico de la OT
    @GetMapping("/listarOT")
    public String mostrarFormListado(@ModelAttribute OT ot, Model model, HttpSession session) {
        User usuario = (User) session.getAttribute("usuario");

        List<OT> ordenes;
        if (usuario.getCargo().getDescriCargo().equalsIgnoreCase("Admin")) {
            ordenes = otServ.listarOrdenadas();
        } else {
            ordenes = otServ.listarUsuarios(usuario.getIdUsuario());
        }

        model.addAttribute("ot", ordenes);
        model.addAttribute("usuario", usuario);
        return "ot/listadoOT";
    }

    // Listado general de la OT
    @GetMapping("/listarOTGenerales")
    public String mostrarFormListadoGeneral(@ModelAttribute OT ot, Model model) {
        model.addAttribute("ot", otServ.listarOrdenadas());
        return "ot/listadoGeneralOT";
    }

    @GetMapping("/ot/nuevo/{id}")
    public String nuevaOT(@PathVariable("id") Long idEquipo, Model model) {
        OT ot = new OT();
        Equipo equipo = equiServ.buscarEquipo(idEquipo);
        ot.setEquipo(equipo);

        // Fila inicial (opcional). Si preferís que no haya fila inicial, comentá estas dos líneas:
        ot.getDetalles().add(new DetalleOT());
        ot.getInsumos().add(new DetalleInsumo());

        EstadosServicio estadosDefecto = estServ.buscarPorID(1L);
        Prioridades prioDefecto = priServ.buscarPorID(2L);
        ot.setPrioridad(prioDefecto);
        ot.setEstadosServicio(estadosDefecto);

        model.addAttribute("servicios", seServ.listarServicios());
        model.addAttribute("insumos", insumoServ.listarInsumos());
        model.addAttribute("persona", peServ.listarPersona());
        model.addAttribute("prioridad", priServ.listarPrioridad());
        model.addAttribute("ot", ot);
        return "ot/formOT";
    }

    @PostMapping("/ot/guardar")
    public String guardarOT(@ModelAttribute OT ot) {
        // Filtrar filas vacías para evitar
        if (ot.getDetalles() != null) {
            ot.setDetalles(
                    ot.getDetalles().stream()
                            .filter(d -> d.getServicios() != null && d.getServicios().getIdServicio() != null)
                            .toList()
            );
        }

        if (ot.getInsumos() != null) {
            ot.setInsumos(
                    ot.getInsumos().stream()
                            .filter(di -> di.getInsumo() != null && di.getInsumo().getIdInsumo() != null)
                            .toList()
            );
        }

        // Reasignar relaciones y cargar entidades completas
        if (ot.getDetalles() != null) {
            ot.getDetalles().forEach(d -> {
                d.setOt(ot);
                Long idServicio = d.getServicios().getIdServicio();
                Servicios servicios = seServ.buscarServ(idServicio);
                d.setServicios(servicios);
            });
        }

        if (ot.getInsumos() != null) {
            ot.getInsumos().forEach(di -> {
                di.setOt(ot);
                Long idInsumo = di.getInsumo().getIdInsumo();
                InsumoRepuesto insumo = insumoServ.buscarPorId(idInsumo);

                if (insumo.getStock() < di.getCantidad()) {
                    throw new IllegalArgumentException(
                            "Stock insuficiente para el insumo: " + insumo.getNombre()
                            + ". Disponible: " + insumo.getStock()
                    );
                }

                di.setInsumo(insumo);
            });
        }

        // Estado por defecto y técnico asignado
        EstadosServicio estadosDefecto = estServ.buscarPorID(1L);
        ot.setEstadosServicio(estadosDefecto);
        User tecnicoAsignado = otServ.asignarTecnicoConMenosOT();
        ot.setUser(tecnicoAsignado);

        // Calcular total con double
        double total = 0.0;

        if (ot.getDetalles() != null) {
            for (DetalleOT d : ot.getDetalles()) {
                total += d.getPrecio(); // precio es double, nunca null
            }
        }

        if (ot.getInsumos() != null) {
            for (DetalleInsumo di : ot.getInsumos()) {
                double precio = di.getPrecio();   // double, nunca null
                int cantidad = di.getCantidad();  // int, nunca null
                if (cantidad <= 0) {
                    cantidad = 1;  // normalizamos
                }
                total += precio * cantidad;
            }
        }

        ot.setPrecioTotal(total);

        otServ.guardarOT(ot);
        return "redirect:/listarOT";
    }

    @GetMapping("/ot/editar/{id}")
    public String editarOT(@PathVariable Long id, HttpSession session, Model model) {
        User usuario = (User) session.getAttribute("usuario");
        OT ot = otServ.buscarOT(id);

        if (ot == null) {
            model.addAttribute("error", "La OT no existe");
            return "redirect:/listarOT";
        }

        String rol = usuario.getCargo().getDescriCargo();

        if (rol.equalsIgnoreCase("Admin")
                || (rol.equalsIgnoreCase("Tecnico") && ot.getUser() != null && ot.getUser().getIdUsuario().equals(usuario.getIdUsuario()))
                || rol.equalsIgnoreCase("Comercial")
                || rol.equalsIgnoreCase("Cajero")) {

            // 🔑 OT completa con sus insumos
            model.addAttribute("ot", ot);

            // Catálogo para el combo
            model.addAttribute("catalogoInsumos", insumoServ.listarInsumos());

            model.addAttribute("prioridad", priServ.listarPrioridad());
            model.addAttribute("estados", estServ.listarEstados());
            model.addAttribute("detalles", ot.getDetalles());

            return "ot/editarOT";

        }

        model.addAttribute("error", "No está autorizado para editar esta OT");
        return "redirect:/listarOT";
    }

    @PostMapping("/ot/editar/{id}")
    public String editarOT(@PathVariable Long id,
            @ModelAttribute OT otForm,
            @RequestParam("observacion") String observacion,
            HttpSession session) {
        User usuario = (User) session.getAttribute("usuario");
        if (usuario == null) {
            return "redirect:/login";
        }

        OT otBD = otServ.buscarOT(id);
        if (otBD == null) {
            return "redirect:/listarOT";
        }

        if (otForm.getEstadosServicio() != null && otForm.getEstadosServicio().getIdEstados() != null) {
            EstadosServicio nuevoEstado = estServ.buscarPorID(otForm.getEstadosServicio().getIdEstados());
            otBD.setEstadosServicio(nuevoEstado);

            if ("Entregado".equalsIgnoreCase(nuevoEstado.getEstadosDescri())) {
                otBD.setFechaEntrega(LocalDate.now());
            }
        }

        // Actualizar estado
        if (otForm.getEstadosServicio() != null && otForm.getEstadosServicio().getIdEstados() != null) {
            EstadosServicio nuevoEstado = estServ.buscarPorID(otForm.getEstadosServicio().getIdEstados());
            otBD.setEstadosServicio(nuevoEstado);
        }

        // Actualizar prioridad
        if (otForm.getPrioridad() != null && otForm.getPrioridad().getIdPrioridad() != null) {
            otBD.setPrioridad(priServ.buscarPorID(otForm.getPrioridad().getIdPrioridad()));
        }

        // Actualizar insumos sin perder los existentes
        if (otForm.getInsumos() != null) {
            for (DetalleInsumo diForm : otForm.getInsumos()) {
                if (diForm.getInsumo() != null && diForm.getInsumo().getIdInsumo() != null) {
                    DetalleInsumo existente = null;

                    // Buscar por idDetalleInsumo
                    if (diForm.getIdDetalleInsumo() != null) {
                        existente = otBD.getInsumos().stream()
                                .filter(di -> di.getIdDetalleInsumo().equals(diForm.getIdDetalleInsumo()))
                                .findFirst()
                                .orElse(null);
                    }

                    InsumoRepuesto insumo = insumoServ.buscarPorId(diForm.getInsumo().getIdInsumo());
                    if (insumo.getStock() < diForm.getCantidad()) {
                        // Mensaje de error y retorno al formulario
                        return "redirect:/ot/editar/" + id + "?error=Stock insuficiente para "
                                + insumo.getNombre() + ". Disponible: " + insumo.getStock();
                    }

                    if (existente != null) {
                        // Actualizar insumo existente
                        existente.setCantidad(diForm.getCantidad() <= 0 ? 1 : diForm.getCantidad());
                        existente.setPrecio(diForm.getPrecio());
                        existente.setObservacion(diForm.getObservacion());
                        existente.setInsumo(insumoServ.buscarPorId(diForm.getInsumo().getIdInsumo()));
                    } else {
                        // Agregar nuevo insumo
                        DetalleInsumo nuevo = new DetalleInsumo();
                        nuevo.setOt(otBD);
                        nuevo.setInsumo(insumoServ.buscarPorId(diForm.getInsumo().getIdInsumo()));
                        nuevo.setCantidad(diForm.getCantidad() <= 0 ? 1 : diForm.getCantidad());
                        nuevo.setPrecio(diForm.getPrecio());
                        nuevo.setObservacion(diForm.getObservacion());
                        otBD.getInsumos().add(nuevo);
                    }
                }
            }
        }

        // Mantener servicios (no se borran ni se recalculan aquí)
        // Mantener precioTotal (no recalcular en edición)
        // Si querés recalcular solo en diagnóstico, hacelo en ese flujo
        otBD.setPrecioTotal(otBD.getPrecioTotal());

        otServ.guardarOT(otBD);

        if (observacion != null && !observacion.trim().isEmpty()) {
            obsServ.agregarObservacion(otBD, usuario, observacion);
        }

        String rol = usuario.getCargo().getDescriCargo();
        if (rol.equalsIgnoreCase("Tecnico")) {
            return "redirect:/listarOTTecnico";
        } else if (rol.equalsIgnoreCase("Cajero")) {
            return "redirect:/listarOTCajero";
        } else {
            return "redirect:/listarOT";
        }
    }

    @GetMapping("/listarOTTecnico")
    public String listarOTTecnico(Model model, HttpSession session) {
        User usuario = (User) session.getAttribute("usuario");
        if (usuario.getCargo().getDescriCargo().equalsIgnoreCase("Tecnico")
                || usuario.getCargo().getDescriCargo().equalsIgnoreCase("Admin")) {

            List<String> estadosTecnico = Arrays.asList(
                    "En diagnóstico", "En reparación", "Registrado", "Aceptado"
            );
            List<OT> ots = otServ.listarPorEStados(estadosTecnico);
            model.addAttribute("ots", ots);
            return "ot/listarOTTecnico";
        }
        return "redirect:/listarOTTecnico";
    }

    @GetMapping("/listarOTCajero")
    public String listarOTCajero(Model model, HttpSession session) {
        User usuario = (User) session.getAttribute("usuario");
        if (usuario.getCargo().getDescriCargo().equalsIgnoreCase("Cajero")
                || usuario.getCargo().getDescriCargo().equalsIgnoreCase("Admin")) {

            List<String> estadosCajero = Arrays.asList(
                    "Presupuestado", "Listo para entrega"
            );
            List<OT> ots = otServ.listarPorEStados(estadosCajero);
            model.addAttribute("ots", ots);
            return "ot/listarOTCajero";
        }
        return "redirect:/listarOTCajero";
    }

    @GetMapping("/listarOTCerradas")
    public String listarOTCerradas(Model model, HttpSession session) {
        User usuario = (User) session.getAttribute("usuario");
        if (usuario == null) {
            return "redirect:/login"; // seguridad básica
        }

        // Estados considerados cerrados
        List<String> estadosCerrados = Arrays.asList("Entregado", "Cancelado");

        List<OT> ots = otServ.listarPorEStados(estadosCerrados);
        model.addAttribute("ots", ots);
        model.addAttribute("usuario", usuario);

        return "ot/listarOTCerradas"; // vista única para todos
    }

    @GetMapping("/ot/detalleCerrada/{id}")
    public String verDetalleOTCerrada(@PathVariable Long id, HttpSession session, Model model) {
        User usuario = (User) session.getAttribute("usuario");
        if (usuario == null) {
            return "redirect:/login"; // seguridad básica
        }

        OT ot = otServ.buscarOT(id);
        if (ot == null) {
            model.addAttribute("error", "La OT no existe");
            return "redirect:/listarOTCerradas";
        }

        // Solo mostrar si está cerrada
        String estado = ot.getEstadosServicio().getEstadosDescri();
        if (!estado.equalsIgnoreCase("Entregado") && !estado.equalsIgnoreCase("Cancelado")
                && !estado.equalsIgnoreCase("Presupuestado")) {
            return "redirect:/listarOT"; // si no está cerrada, no se muestra aquí
        }

        model.addAttribute("ot", ot);
        model.addAttribute("detalles", ot.getDetalles());
        model.addAttribute("insumos", ot.getInsumos());
        model.addAttribute("observaciones", ot.getObservaciones());

        return "ot/detalleOTCerrada"; // vista solo lectura
    }

    @GetMapping("/ot/pdf/{id}")
    public void generarPdf(@PathVariable Long id, HttpServletResponse response) throws Exception {
        OT ot = otServ.buscarOT(id);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=OT_" + ot.getIdOt() + ".pdf");

        Context context = new Context();
        context.setVariable("ot", ot);
        context.setVariable("detalles", ot.getDetalles());
        context.setVariable("insumos", ot.getInsumos());
        context.setVariable("observaciones", ot.getObservaciones());

        String htmlContent = templateEngine.process("ot/detalleOTCerrada-pdf", context);
        System.out.println(htmlContent);

        try (OutputStream out = response.getOutputStream()) {
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(htmlContent, null); // base URL null
            renderer.layout();
            renderer.createPDF(out, false);
            renderer.finishPDF(); // asegura cierre correcto
        }
    }

}
