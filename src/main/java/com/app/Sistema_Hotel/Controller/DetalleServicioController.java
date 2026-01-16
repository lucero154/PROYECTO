package com.app.Sistema_Hotel.Controller;

import java.util.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.app.Sistema_Hotel.Model.DetalleServicio;
import com.app.Sistema_Hotel.Repository.DetalleServicioRepository;


@RestController
@RequestMapping("/api/detalleServicio")
@CrossOrigin(origins = "http://localhost:4200")
public class DetalleServicioController {

/*

    @Autowired
    private DetalleServicioRepository repo;

    // --- Obtener todos los detalles ---
    @GetMapping
    public List<DetalleServicio> listarDetalles() {
        return repo.findAll();
    }

    // --- Obtener un detalle por ID ---
    @GetMapping("/{id}")
    public Optional<DetalleServicio> obtenerDetallePorId(@PathVariable Integer id) {
        return repo.findById(id);
    }

    // --- Crear un nuevo detalle ---
    @PostMapping
    public DetalleServicio crearDetalle(@RequestBody DetalleServicio detalleServicio) {
        return repo.save(detalleServicio);
    }

    // --- Actualizar un detalle existente ---
    /*@PutMapping("/{id}")
    public DetalleServicio actualizarDetalle(@PathVariable Integer id, @RequestBody DetalleServicio detalleActualizado) {
        return detalleServicioRepository.findById(id)
                .map(detalle -> {
                    detalle.setReserva(detalleActualizado.getReserva());
                    detalle.setServicio(detalleActualizado.getServicio());
                    detalle.setCantidad(detalleActualizado.getCantidad());
                    detalle.setSubtotal(detalleActualizado.getSubtotal());
                    return detalleServicioRepository.save(detalle);
                })
                .orElseGet(() -> {
                    detalleActualizado.setId_detalle(id);
                    return detalleServicioRepository.save(detalleActualizado);
                });
    }

    // --- Eliminar un detalle ---
    @DeleteMapping("/{id}")
    public void eliminarDetalle(@PathVariable Integer id) {
        repo.deleteById(id);
    }*/
}

