package com.app.Sistema_Hotel.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.Sistema_Hotel.Model.Servicio;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Integer> {

}
