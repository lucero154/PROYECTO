package com.app.Sistema_Hotel.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.Sistema_Hotel.Model.Servicio;
import com.app.Sistema_Hotel.Repository.ServicioRepository;

@RestController
@RequestMapping("/api/servicio")
@CrossOrigin(origins = "http://localhost:4200")
public class ServicioController {
	/*
	@Autowired
    private ServicioRepository repo;
	
    @GetMapping
    public List<Servicio> listar() {
        return repo.findAll();
    }

    
    @PostMapping
    public Servicio guardar(@RequestBody Servicio s) {
        return repo.save(s);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        repo.deleteById(id);
    }*/

}
