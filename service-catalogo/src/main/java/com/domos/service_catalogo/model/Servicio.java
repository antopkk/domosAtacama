package main.java.com.domos.service_catalogo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "servicio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idServicio;

    @NotBlank(message = "El nombre del servicio es obligatorio")
    @Column(length = 100, nullable = false)
    private String nombreServicio;

    @Column(length = 255)
    private String descripcion;

    @NotNull(message = "El precio base es obligatorio")
    @Column(nullable = false)
    private Double precioBase;
}