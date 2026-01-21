package com.app.Sistema_Hotel.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.app.Sistema_Hotel.Model.Reserva;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Integer> {

    @Query("SELECT COUNT(r) FROM Reserva r WHERE r.fechaEntrada = CURRENT_DATE")
    long countReservasHoy();
}
