package com.example.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class DetalleInsumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetalleInsumo;

    @ManyToOne
    @JoinColumn(name = "id_ot")
    private OT ot;

    @ManyToOne
    @JoinColumn(name = "id_insumo")
    private InsumoRepuesto insumo;

    private double precio;
    private String observacion;
    private int cantidad; // para controlar stock

    // Getters y Setters
    public Long getIdDetalleInsumo() {
        return idDetalleInsumo;
    }

    public void setIdDetalleInsumo(Long idDetalleInsumo) {
        this.idDetalleInsumo = idDetalleInsumo;
    }

    public OT getOt() {
        return ot;
    }

    public void setOt(OT ot) {
        this.ot = ot;
    }

    public InsumoRepuesto getInsumo() {
        return insumo;
    }

    public void setInsumo(InsumoRepuesto insumo) {
        this.insumo = insumo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
