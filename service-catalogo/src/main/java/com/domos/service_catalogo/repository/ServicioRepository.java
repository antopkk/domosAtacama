package main.java.com.domos.service_catalogo.repository;

import com.domosatacama.catalogo.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {
}
