/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.repositorio;

import com.example.modelo.OT;
import com.example.modelo.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OTRepositorio extends JpaRepository<OT, Long>{
    long countByUserAndEstadosServicio_IdEstadosNotIn(User user, List<Long> idsEstados);
    List<OT> findAllByOrderByFechaRegistroAscPrioridadPrioridadDesc();
    List<OT> findByUserIdUsuario(Long id);
    List<OT> findByEstadosServicio_EstadosDescriIn(List<String> estados);
}
