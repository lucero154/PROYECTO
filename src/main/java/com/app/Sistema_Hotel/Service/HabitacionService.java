package com.app.Sistema_Hotel.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.Sistema_Hotel.Model.Habitacion;
import com.app.Sistema_Hotel.Repository.HabitacionRepository;

@Service
public class HabitacionService {

    @Autowired
    private HabitacionRepository repo;

    // LISTAR
    public List<Habitacion> listar() {
        return repo.findAll();
    }

    // BUSCAR POR ID (NECESARIO)
    public Habitacion buscarPorId(Integer id) {
        return repo.findById(id)
                   .orElse(null);
    }

    // GUARDAR / CREAR
    public Habitacion guardar(Habitacion habitacion) {
        return repo.save(habitacion);
    }

    // ACTUALIZAR
    public Habitacion actualizar(Integer id, Habitacion habActualizada) {
        return repo.findById(id)
                .map(hab -> {
                    hab.setNumero(habActualizada.getNumero());
                    hab.setTipo(habActualizada.getTipo());
                    hab.setEstado(habActualizada.getEstado());
                    hab.setPrecio_noche(habActualizada.getPrecio_noche());
                    return repo.save(hab);
                })
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada con id " + id));
    }

    // ELIMINAR
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}
