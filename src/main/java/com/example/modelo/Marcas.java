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
public class Marcas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMarcas;
    private String descriMarcas;

    public Long getIdMarcas() {
        return idMarcas;
    }

    public void setIdMarcas(Long idMarcas) {
        this.idMarcas = idMarcas;
    }

    public String getDescriMarcas() {
        return descriMarcas;
    }

    public void setDescriMarcas(String descriMarcas) {
        this.descriMarcas = descriMarcas;
    }

    
    
}
