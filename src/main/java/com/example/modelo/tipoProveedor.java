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
public class tipoProveedor {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long idTipoProv;
  private String descripTipoProv;

    public Long getIdTipoProv() {
        return idTipoProv;
    }

    public void setIdTipoProv(Long idTipoProv) {
        this.idTipoProv = idTipoProv;
    }

    public String getDescripTipoProv() {
        return descripTipoProv;
    }

    public void setDescripTipoProv(String descripTipoProv) {
        this.descripTipoProv = descripTipoProv;
    }
  
  
  
}
