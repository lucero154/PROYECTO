package com.app.Sistema_Hotel.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.Sistema_Hotel.Model.Usuario;
import com.app.Sistema_Hotel.Repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    public List<Usuario> listar() {
        return repo.findAll();
    }

    public Usuario login(String username, String password) {
        Usuario encontrado = repo.findByUsername(username);

        if (encontrado != null && encontrado.getPassword().equals(password)) {
            return encontrado;
        }
        return null;
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }

    
}
