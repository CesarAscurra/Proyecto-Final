package com.example.servicio;

import com.example.modelo.Persona;
import com.example.repositorio.PersonaRepositorio;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PersonaServicio {
    
    private PersonaRepositorio persoRepo;
    public PersonaServicio(PersonaRepositorio persoRepo){
        this.persoRepo = persoRepo;
    }
    
    public void guardarPersona (Persona persona){
        persoRepo.save(persona);
    }
    
    public List<Persona> listarPersona(){
        return persoRepo.findAll();
    }
    
    public Persona buscarPersona(Long id){
        return persoRepo.findById(id).orElse(null);
    }
    
    public void eliminarPersona (Long id){
        persoRepo.deleteById(id);
    }
    
    public List<Persona> buscarFiltro(String dato){
        return persoRepo.findByDocumentoContainingOrNombreContainingOrApellidoContainingOrTelefonoContaining(dato, dato, dato, dato);      
    }
    
    public List<Persona> listarPersonaSinUsuario() {
        return persoRepo.findByUsuarioIsNull(); 
    }
    
    public List<Persona> listarPersonaSinProveedor(){
        return persoRepo.findByProveedorIsNull();
    }
}
