package com.app.Sistema_Hotel.Service;

import com.app.Sistema_Hotel.Model.Reserva;
import com.app.Sistema_Hotel.Model.Habitacion;
import com.app.Sistema_Hotel.Repository.ReservaRepository;
import com.app.Sistema_Hotel.Repository.HabitacionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepo;

    @Autowired
    private HabitacionRepository habitacionRepo;

    // ===============================
    // CREAR RESERVA
    // ===============================
      public Reserva crearReserva(Reserva reserva) {

    // 1️⃣ Validación clave
    if (reserva.getHabitacion() == null ||
        reserva.getHabitacion().getId_habitacion() == null) {
        throw new RuntimeException("Debe seleccionar una habitación");
    }

    Integer idHabitacion = reserva.getHabitacion().getId_habitacion();

    Habitacion habitacion = habitacionRepo.findById(idHabitacion)
            .orElseThrow(() -> new RuntimeException("La habitación no existe"));

    // 2️⃣ Verificar disponibilidad
    if (!"DISPONIBLE".equalsIgnoreCase(habitacion.getEstado())) {
        throw new RuntimeException("La habitación no está disponible");
    }

    // 3️⃣ Validar fechas
    LocalDate entrada = reserva.getFechaEntrada();
    LocalDate salida = reserva.getFechaSalida();

    if (entrada == null || salida == null) {
        throw new RuntimeException("Las fechas son obligatorias");
    }

    if (!salida.isAfter(entrada)) {
        throw new RuntimeException("La fecha de salida debe ser posterior");
    }

    // 4️⃣ Calcular noches
    long noches = ChronoUnit.DAYS.between(entrada, salida);

    // 5️⃣ Calcular total
    reserva.setTotal(noches * habitacion.getPrecio_noche());

    // 6️⃣ Cambiar estado de habitación
    habitacion.setEstado("OCUPADA");
    habitacionRepo.save(habitacion);

    // 7️⃣ Estado inicial de reserva (ENUM)
    reserva.setEstado(Reserva.Estado.PENDIENTE);

    // 8️⃣ Asignar habitación completa
    reserva.setHabitacion(habitacion);

    // 9️⃣ Guardar
    return reservaRepo.save(reserva);
}
    // ===============================
    // LISTAR
    // ===============================
    public List<Reserva> listarReservas() {
        return reservaRepo.findAll();
    }

    // ===============================
    // OBTENER POR ID
    // ===============================
    public Reserva obtenerPorId(Integer id) {
        return reservaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    // ===============================
    // ACTUALIZAR
    // ===============================
    public Reserva actualizarReserva(Integer id, Reserva nueva) {

        Reserva existente = obtenerPorId(id);

        // Validar fechas
        LocalDate entrada = nueva.getFechaEntrada();
        LocalDate salida = nueva.getFechaSalida();

        if (!salida.isAfter(entrada)) {
            throw new RuntimeException("La fecha de salida debe ser posterior a la fecha de entrada");
        }

        existente.setFechaEntrada(entrada);
        existente.setFechaSalida(salida);
        existente.setEstado(nueva.getEstado());

        // Recalcular total
        Habitacion habitacion = existente.getHabitacion();
        long noches = ChronoUnit.DAYS.between(entrada, salida);
        existente.setTotal(noches * habitacion.getPrecio_noche());

        return reservaRepo.save(existente);
    }

    // ===============================
    // ELIMINAR
    // ===============================
    public void eliminarReserva(Integer id) {

        Reserva reserva = obtenerPorId(id);

        // Liberar habitación
        Habitacion habitacion = reserva.getHabitacion();
        habitacion.setEstado("DISPONIBLE");
        habitacionRepo.save(habitacion);

        reservaRepo.delete(reserva);
    }
}
