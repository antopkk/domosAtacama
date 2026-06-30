package main.java.com.domos.service_catalogo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class ExploracionService {

    @Autowired
    private ExploracionRepository exploracionRepository;

    @Autowired
    private WebClient personalWebClient;

    public List<Exploracion> listarTodos() {
        return exploracionRepository.findAll();
    }

    public Exploracion buscarPorId(Long id) {
        return exploracionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro exploracion con id " + id));
    }

    public Exploracion guardar(Exploracion exploracion) {
        validarGuia(exploracion.getIdGuia());
        validarOperador(exploracion.getIdOperador());
        return exploracionRepository.save(exploracion);
    }

    public Exploracion actualizar(Long id, Exploracion datos) {
        Exploracion existente = buscarPorId(id);
        validarGuia(datos.getIdGuia());
        validarOperador(datos.getIdOperador());
        existente.setIdGuia(datos.getIdGuia());
        existente.setIdOperador(datos.getIdOperador());
        existente.setVehiculo(datos.getVehiculo());
        existente.setTipoExploracion(datos.getTipoExploracion());
        existente.setRuta(datos.getRuta());
        existente.setDificultad(datos.getDificultad());
        return exploracionRepository.save(existente);
    }

    public void eliminar(Long id) {
        Exploracion existente = buscarPorId(id);
        exploracionRepository.delete(existente);
    }

    private void validarGuia(Long idGuia) {
        try {
            personalWebClient.get()
                    .uri("/api/guias/{id}", idGuia)
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
        } catch (Exception e) {
            throw new ResourceNotFoundException("No se encontro guia con id " + idGuia);
        }
    }

    private void validarOperador(Long idOperador) {
        try {
            personalWebClient.get()
                    .uri("/api/operadores/{id}", idOperador)
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
        } catch (Exception e) {
            throw new ResourceNotFoundException("No se encontro operador con id " + idOperador);
        }
    }
}
