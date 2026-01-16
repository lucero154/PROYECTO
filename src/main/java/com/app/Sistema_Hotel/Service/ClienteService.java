package com.app.Sistema_Hotel.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.app.Sistema_Hotel.Model.Cliente;
import com.app.Sistema_Hotel.Repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repo;

    // 🔹 LISTAR TODOS
    public List<Cliente> listar() {
        return repo.findAll();
    }

    // 🔹 BUSCAR POR ID
    public Cliente buscarPorId(Integer id) {
        return repo.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Cliente no encontrado con ID: " + id
                )
            );
    }

    // 🔹 GUARDAR NUEVO CLIENTE
    public Cliente guardar(Cliente c) {

        // Validación ejemplo
        if (c.getDni() == null || c.getDni().length() != 8) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El DNI debe contener exactamente 8 dígitos"
            );
        }

        return repo.save(c);
    }

    // 🔹 ACTUALIZAR CLIENTE
    public Cliente actualizar(Integer id, Cliente c) {
        Cliente existente = buscarPorId(id);

        existente.setNombre(c.getNombre());
        existente.setDni(c.getDni());
        existente.setTelefono(c.getTelefono());
        existente.setEmail(c.getEmail());
        existente.setDireccion(c.getDireccion());

        return repo.save(existente);
    }

    // 🔹 ELIMINAR CLIENTE
    public void eliminar(Integer id) {
        Cliente existente = buscarPorId(id);
        repo.delete(existente);
    }
}
