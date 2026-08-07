/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicio;

import com.example.modelo.DetalleInsumo;
import com.example.modelo.DetalleOT;
import com.example.modelo.InsumoRepuesto;
import com.example.modelo.OT;
import com.example.modelo.User;
import com.example.repositorio.OTRepositorio;
import com.example.repositorio.UsuarioRepositorio;
import jakarta.transaction.Transactional;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OTServicio {
    @Autowired
    private OTRepositorio otRepo;
    @Autowired
    private UsuarioRepositorio usuRepo;
    @Autowired
    private InsumoRepuestoServicio insumoServ;
    /*public void guardarOT(OT ot){
        otRepo.save(ot);
    }*/
    
    public OT buscarOT(Long id){
        return otRepo.findById(id).orElse(null);
    }
    
    public List<OT> listarOt(){
        return otRepo.findAll();
    } 
    
@Transactional
public OT guardarOT(OT ot){
    for(DetalleOT detalle : ot.getDetalles()){
        detalle.setOt(ot);
    }

    for(DetalleInsumo di : ot.getInsumos()){
        di.setOt(ot);
        InsumoRepuesto insumo = insumoServ.buscarPorId(di.getInsumo().getIdInsumo());
        int nuevoStock = insumo.getStock() - di.getCantidad();
        if (nuevoStock < 0) {
            throw new IllegalStateException("Stock insuficiente para " + insumo.getNombre());
        }
        insumo.setStock(nuevoStock);
        insumoServ.guardar(insumo);
        di.setPrecio(insumo.getPrecioUnitario().doubleValue());
    }

    double totalServicios = ot.getDetalles().stream()
            .mapToDouble(DetalleOT::getPrecio)
            .sum();

    double totalInsumos = ot.getInsumos().stream()
            .mapToDouble(di -> di.getPrecio() * di.getCantidad())
            .sum();

    ot.setPrecioTotal(totalServicios + totalInsumos);

    return otRepo.save(ot);
}

    
    public User asignarTecnicoConMenosOT() {
        List<User> tecnicos = usuRepo.findByCargo_idCargo(2L); // IDs de estados que NO cuentan (ej: Listo para entrega = 3, Entregado = 4) 
        List<Long> estadosExcluidos = Arrays.asList(3L, 4L); 
        User elegido = null; 
        long min = Long.MAX_VALUE; 
        for (User t : tecnicos) { 
            long cantidad = otRepo.countByUserAndEstadosServicio_IdEstadosNotIn(t, estadosExcluidos); 
            if (cantidad < min) { min = cantidad; elegido = t; 
            } 
        } 
        return elegido; 
    }
    
    public List<OT> listarOrdenadas() { 
        return otRepo.findAllByOrderByFechaRegistroAscPrioridadPrioridadDesc(); 
    }
    
    public List<OT> listarUsuarios(Long id){
        return otRepo.findByUserIdUsuario(id);
    }
    
    public List<OT> listarPorEStados(List<String> estados){
        return otRepo.findByEstadosServicio_EstadosDescriIn(estados);
    }
    
}
