package com.app.Sistema_Hotel.Service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.Sistema_Hotel.Repository.ClienteRepository;
import com.app.Sistema_Hotel.Repository.HabitacionRepository;
import com.app.Sistema_Hotel.Repository.ReservaRepository;

@Service
public class DashboardService {

    @Autowired
    private HabitacionRepository habitacionRepository;

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public Map<String, Object> obtenerResumen() {

        Map<String, Object> data = new HashMap<>();

        data.put("habitacionesDisponibles",
                habitacionRepository.countByEstado("DISPONIBLE"));

        data.put("habitacionesOcupadas",
                habitacionRepository.countByEstado("OCUPADA"));

        data.put("habitacionesMantenimiento",
                habitacionRepository.countByEstado("MANTENIMIENTO"));

        data.put("reservasHoy",
                reservaRepository.countReservasHoy());

        data.put("clientesRegistrados",
                clienteRepository.count());

        return data;
    }
}
