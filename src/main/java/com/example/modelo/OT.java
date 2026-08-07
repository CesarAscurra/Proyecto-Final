/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class OT {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOt;
    private LocalDate fechaRegistro, fechaEntrega;
    private double precioTotal;

    @ManyToOne
    @JoinColumn(name = "idEquipo")
    private Equipo equipo;

    @ManyToOne
    @JoinColumn(name = "idUsuario")
    private User user;

    @ManyToOne
    @JoinColumn(name = "idEstado")
    private EstadosServicio estadosServicio;

    @ManyToOne
    @JoinColumn(name = "idPrioridad")
    private Prioridades prioridad;

    @OneToMany(mappedBy = "ot", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ObservacionOT> observaciones = new ArrayList<>();

    @OneToMany(
            mappedBy = "ot",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<DetalleOT> detalles = new ArrayList<>();
    
    @OneToMany(mappedBy = "ot", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleInsumo> insumos = new ArrayList<>();
    

    public Long getIdOt() {
        return idOt;
    }

    public void setIdOt(Long idOt) {
        this.idOt = idOt;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public EstadosServicio getEstadosServicio() {
        return estadosServicio;
    }

    public void setEstadosServicio(EstadosServicio estadosServicio) {
        this.estadosServicio = estadosServicio;
    }

    public Prioridades getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridades prioridad) {
        this.prioridad = prioridad;
    }

    public List<DetalleOT> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleOT> detalles) {
        this.detalles = detalles;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public List<ObservacionOT> getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(List<ObservacionOT> observaciones) {
        this.observaciones = observaciones;
    }

    public List<DetalleInsumo> getInsumos() {
        return insumos;
    }

    public void setInsumos(List<DetalleInsumo> insumos) {
        this.insumos = insumos;
    }
    
    
    
    

}
