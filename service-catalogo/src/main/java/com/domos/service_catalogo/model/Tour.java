package main.java.com.domos.service_catalogo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tour")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTour;

    @NotNull(message = "El servicio asociado es obligatorio")
    @ManyToOne
    @JoinColumn(name = "idServicio", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Servicio servicio;

    @NotNull(message = "El id del guia asignado es obligatorio")
    @Column(nullable = false)
    private Long idGuia;

    @NotNull(message = "El id del operador es obligatorio")
    @Column(nullable = false)
    private Long idOperador;

    @NotNull(message = "La duracion en horas es obligatoria")
    @Column(nullable = false)
    private Double duracionHoras;

    @Column(length = 20)
    private String dificultad;

    @Column(length = 100)
    private String puntoEncuentro;
}
