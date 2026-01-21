package com.app.Sistema_Hotel.Controller;

import com.app.Sistema_Hotel.Model.Reserva;
import com.app.Sistema_Hotel.Service.ReservaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    // =============================
    // GET - LISTAR TODAS LAS RESERVAS
    // =============================
    @GetMapping
    public ResponseEntity<List<Reserva>> listar() {
        return ResponseEntity.ok(reservaService.listarReservas());
    }

    // =============================
    // GET - OBTENER RESERVA POR ID
    // =============================
    @GetMapping("/{id}")
    public ResponseEntity<Reserva> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(reservaService.obtenerPorId(id));
    }

    // =============================
    // POST - CREAR RESERVA
    // =============================
    @PostMapping
public ResponseEntity<Reserva> crear(@RequestBody Reserva reserva) {
  if (reserva.getHabitacion() == null || reserva.getHabitacion().getId_habitacion() == null) {
    throw new RuntimeException("Debe seleccionar una habitación");
}


    Reserva reservaGuardada = reservaService.crearReserva(reserva);

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(reservaGuardada);
}


    // =============================
    // PUT - ACTUALIZAR RESERVA
    // =============================
    @PutMapping("/{id}")
    public ResponseEntity<Reserva> actualizar(
            @PathVariable Integer id,
            @RequestBody Reserva reserva) {

        Reserva actualizada = reservaService.actualizarReserva(id, reserva);
        return ResponseEntity.ok(actualizada);
    }

    // =============================
    // DELETE - ELIMINAR RESERVA
    // =============================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {

        reservaService.eliminarReserva(id);

        return ResponseEntity.noContent().build();
    }
}
