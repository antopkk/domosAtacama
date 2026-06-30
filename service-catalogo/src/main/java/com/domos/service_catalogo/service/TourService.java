package main.java.com.domos.service_catalogo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class TourService {

    @Autowired
    private TourRepository tourRepository;

    @Autowired
    private WebClient personalWebClient;

    public List<Tour> listarTodos() {
        return tourRepository.findAll();
    }

    public Tour buscarPorId(Long id) {
        return tourRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro tour con id " + id));
    }

    public Tour guardar(Tour tour) {
        validarGuia(tour.getIdGuia());
        validarOperador(tour.getIdOperador());
        return tourRepository.save(tour);
    }

    public Tour actualizar(Long id, Tour datos) {
        Tour existente = buscarPorId(id);
        validarGuia(datos.getIdGuia());
        validarOperador(datos.getIdOperador());
        existente.setServicio(datos.getServicio());
        existente.setIdGuia(datos.getIdGuia());
        existente.setIdOperador(datos.getIdOperador());
        existente.setDuracionHoras(datos.getDuracionHoras());
        existente.setDificultad(datos.getDificultad());
        existente.setPuntoEncuentro(datos.getPuntoEncuentro());
        return tourRepository.save(existente);
    }

    public void eliminar(Long id) {
        Tour existente = buscarPorId(id);
        tourRepository.delete(existente);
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
