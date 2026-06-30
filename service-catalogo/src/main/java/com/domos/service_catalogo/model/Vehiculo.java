package main.java.com.domos.service_catalogo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vehiculo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehiculo;

    @NotBlank(message = "La patente es obligatoria")
    @Column(unique = true, length = 10, nullable = false)
    private String patente;

    @NotBlank(message = "El modelo es obligatorio")
    @Column(length = 50, nullable = false)
    private String modelo;

    @NotNull(message = "La capacidad de pasajeros es obligatoria")
    @Column(nullable = false)
    private Integer capacidadPasajeros;

    private String estado = "DISPONIBLE";
}
