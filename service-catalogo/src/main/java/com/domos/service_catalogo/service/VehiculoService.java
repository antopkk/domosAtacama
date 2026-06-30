package main.java.com.domos.service_catalogo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    public List<Vehiculo> listarTodos() {
        return vehiculoRepository.findAll();
    }

    public Vehiculo buscarPorId(Long id) {
        return vehiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro vehiculo con id " + id));
    }

    public Vehiculo guardar(Vehiculo vehiculo) {
        return vehiculoRepository.save(vehiculo);
    }

    public Vehiculo actualizar(Long id, Vehiculo datos) {
        Vehiculo existente = buscarPorId(id);
        existente.setPatente(datos.getPatente());
        existente.setModelo(datos.getModelo());
        existente.setCapacidadPasajeros(datos.getCapacidadPasajeros());
        existente.setEstado(datos.getEstado());
        return vehiculoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Vehiculo existente = buscarPorId(id);
        vehiculoRepository.delete(existente);
    }
}
