package main.java.com.domos.service_catalogo.repository;

import com.domosatacama.catalogo.model.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourRepository extends JpaRepository<Tour, Long> {
}
