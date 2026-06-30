package main.java.com.domos.service_catalogo.repository;

import com.domosatacama.catalogo.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
}
