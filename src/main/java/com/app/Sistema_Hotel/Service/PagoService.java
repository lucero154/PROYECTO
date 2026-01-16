package com.app.Sistema_Hotel.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.Sistema_Hotel.Model.Pago;
import com.app.Sistema_Hotel.Repository.PagoRepository;

@Service
public class PagoService {

    @Autowired
    private PagoRepository repo;

    public List<Pago> listar() {
        return repo.findAll();
    }

    public Pago guardar(Pago p) {
        return repo.save(p);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}
