
package com.example.servicio;

import com.example.modelo.Ciudad;
import com.example.repositorio.CiudadRepositorio;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CiudadServicio {
    private CiudadRepositorio ciuRepo;
    public CiudadServicio(CiudadRepositorio ciuRepo){
        this.ciuRepo = ciuRepo;
    }
    
    public void guardarCiudad(Ciudad ciudad){
        ciuRepo.save(ciudad);
    }
    
    public List<Ciudad> listarCiudad(){
        return ciuRepo.findAll();
    }
    
    public Ciudad buscarCiudad(Long id){
        return ciuRepo.findById(id).orElse(null);
    }
    
    public void eliminarCiudad(Long id){
        ciuRepo.deleteById(id);
    }
}
