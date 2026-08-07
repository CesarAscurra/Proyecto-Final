/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EstadosServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEstados;
    private String estadosDescri;

    public Long getIdEstados() {
        return idEstados;
    }

    public void setIdEstados(Long idEstados) {
        this.idEstados = idEstados;
    }

    public String getEstadosDescri() {
        return estadosDescri;
    }

    public void setEstadosDescri(String estadosDescri) {
        this.estadosDescri = estadosDescri;
    }

}
