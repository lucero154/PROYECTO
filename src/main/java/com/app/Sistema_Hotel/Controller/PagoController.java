package com.app.Sistema_Hotel.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.app.Sistema_Hotel.Model.Pago;
import com.app.Sistema_Hotel.Service.PagoService;

@RestController
@RequestMapping("/api/pago")
@CrossOrigin(origins = "http://localhost:4200")
public class PagoController {
/*
    @Autowired
    private PagoService service;

    @GetMapping
    public List<Pago> listar() {
        return service.listar();
    }

    @PostMapping
    public Pago guardar(@RequestBody Pago p) {
        return service.guardar(p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }*/
}
