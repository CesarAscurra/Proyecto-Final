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
public class CatEquipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCatEquipo;
    private String descrip;

    public Long getIdCatEquipo() {
        return idCatEquipo;
    }

    public void setIdCatEquipo(Long idCatEquipo) {
        this.idCatEquipo = idCatEquipo;
    }

    public String getDescrip() {
        return descrip;
    }

    public void setDescrip(String descrip) {
        this.descrip = descrip;
    }
    
    
}
