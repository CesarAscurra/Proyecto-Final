package com.example.repositorio;
import com.example.modelo.ObservacionOT;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObservacionOTRepositorio extends JpaRepository<ObservacionOT, Long> {

    // Listar todas las observaciones de una OT específica
    List<ObservacionOT> findByOtIdOt(Long idOt);

    // Listar todas las observaciones hechas por un usuario específico
    List<ObservacionOT> findByUsuarioIdUsuario(Long idUsuario);

    // Opcional: ordenar las observaciones por fecha
    List<ObservacionOT> findByOtIdOtOrderByFechaAsc(Long idOt);
}
