/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.OT;
import com.example.modelo.ObservacionOT;
import com.example.modelo.User;
import com.example.repositorio.ObservacionOTRepositorio;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ObservacionOTServicio {
    @Autowired
    private ObservacionOTRepositorio repo;
    
    public void agregarObservacion(OT ot, User usuario, String comentario) {
        ObservacionOT obs = new ObservacionOT();
        obs.setOt(ot);
        obs.setUsuario(usuario);
        obs.setComentario(comentario);
        obs.setFecha(LocalDateTime.now());
        repo.save(obs);
    }
    
    public List<ObservacionOT> listarPorOT(Long idOt) {
        return repo.findByOtIdOtOrderByFechaAsc(idOt);
    }
    
    public List<ObservacionOT> listarPorUsuario(Long idUsuario) {
        return repo.findByUsuarioIdUsuario(idUsuario);
    }
}
