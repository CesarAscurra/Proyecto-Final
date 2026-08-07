package com.example.modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table (name="persona")
public class Persona implements Serializable{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPersona;
    private String documento ,nombre, apellido, email, telefono, direccion;
    private LocalDate fechaNacimiento;
    
    @ManyToOne
    @JoinColumn(name = "barrio_id")
    private Barrio barrio;

    @ManyToOne
    @JoinColumn(name = "sexualidad_id")
    private Sexualidad sexualidad;

    @ManyToOne
    @JoinColumn(name = "ciudad_id")
    private Ciudad ciudad;
    
    @OneToOne(mappedBy = "persona", cascade = CascadeType.ALL)
    private proveedores proveedor;

    @OneToOne(mappedBy = "persona", cascade = CascadeType.ALL)
    private User usuario;
    
    @Transient 
    private boolean tieneEquipos;

    @Override
    public String toString(){
        return "Cliente [id_Persona ="+idPersona+",nombre="+nombre+ ","
                + "apellido="+apellido+",telefono="+telefono+"]";
    }

    public Long getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(Long idPersona) {
        this.idPersona = idPersona;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Sexualidad getSexualidad() {
        return sexualidad;
    }

    public void setSexualidad(Sexualidad sexualidad) {
        this.sexualidad = sexualidad;
    }

    public Barrio getBarrio() {
        return barrio;
    }

    public void setBarrio(Barrio barrio) {
        this.barrio = barrio;
    }

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    public User getUsuario() {
        return usuario;
    }

    public void setUsuario(User usuario) {
        this.usuario = usuario;
    }

    public boolean isTieneEquipos() {
        return tieneEquipos;
    }

    public void setTieneEquipos(boolean tieneEquipos) {
        this.tieneEquipos = tieneEquipos;
    }

    public proveedores getProveedor() {
        return proveedor;
    }

    public void setProveedor(proveedores proveedor) {
        this.proveedor = proveedor;
    }
    
    
    
}
