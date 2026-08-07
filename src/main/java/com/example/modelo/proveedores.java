/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class proveedores {
    @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long idProveedor;
   private String estado, observacion;
   
   @OneToOne
   @JoinColumn(name = "idPersona", unique = true)
   private Persona persona;
   @ManyToOne
   @JoinColumn(name = "idTipoProveedor")
   private tipoProveedor tipoProveedor;

    public Long getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Long idProveedor) {
        this.idProveedor = idProveedor;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public tipoProveedor getTipoProveedor() {
        return tipoProveedor;
    }

    public void setTipoProveedor(tipoProveedor tipoProveedor) {
        this.tipoProveedor = tipoProveedor;
    }

    
   
   
   
}
