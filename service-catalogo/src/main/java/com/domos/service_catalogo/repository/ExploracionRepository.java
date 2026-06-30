package main.java.com.domos.service_catalogo.repository;

import com.domosatacama.catalogo.model.Exploracion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExploracionRepository extends JpaRepository<Exploracion, Long> {
}