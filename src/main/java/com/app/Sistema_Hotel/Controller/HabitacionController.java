package com.app.Sistema_Hotel.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.app.Sistema_Hotel.Model.Habitacion;
import com.app.Sistema_Hotel.Service.HabitacionService;

import java.util.List;

@RestController
@RequestMapping("/api/habitacion")
@CrossOrigin(origins = "http://localhost:4200")
public class HabitacionController {

    @Autowired
    private HabitacionService service;

    // LISTAR
    @GetMapping
    public List<Habitacion> listarHabitaciones() {
        return service.listar();
    }

    // CREAR
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Habitacion crearHabitacion(@RequestBody Habitacion habitacion) {
        return service.guardar(habitacion);
    }

    // PUT
    @PutMapping("/{id}")
    public Habitacion actualizarHabitacion(@PathVariable Integer id,
                                           @RequestBody Habitacion habitacion) {
        return service.actualizar(id, habitacion);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarHabitacion(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
