package com.app.Sistema_Hotel.Controller;

import com.app.Sistema_Hotel.Model.Rol;
import com.app.Sistema_Hotel.Model.Usuario;
import com.app.Sistema_Hotel.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin/usuarios")
public class AdminController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 🔒 Solo ADMIN_MASTER puede acceder
    @PreAuthorize("hasRole('ADMIN_MASTER')")
    @PostMapping("/crear")
    public ResponseEntity<Map<String, String>> crearUsuario(@RequestBody Usuario usuario) {

        // Validar si el username ya existe
        if (usuarioRepository.findByUsername(usuario.getUsername()) != null) {
            return ResponseEntity
                    .status(409)
                    .body(Map.of("error", "El usuario ya existe"));
        }

        // Codificar la contraseña
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        // Guardar usuario con el rol enviado (ADMIN o RECEPCIONISTA)
        usuarioRepository.save(usuario);

        return ResponseEntity.ok(Map.of("message", "Usuario creado exitosamente"));
    }
}
