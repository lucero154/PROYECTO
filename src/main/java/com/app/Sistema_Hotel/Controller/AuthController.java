package com.app.Sistema_Hotel.Controller;

import com.app.Sistema_Hotel.Model.Rol;
import com.app.Sistema_Hotel.Model.Usuario;
import com.app.Sistema_Hotel.Repository.UsuarioRepository;
import com.app.Sistema_Hotel.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // ✅ REGISTRO PÚBLICO: Siempre Recepcionista
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody Usuario usuario) {

        // 🔍 Validar si el username ya existe
        if (usuarioRepository.findByUsername(usuario.getUsername()) != null) {
            return ResponseEntity
                    .status(409)
                    .body(Map.of("error", "El nombre de usuario ya existe"));
        }

        // 🔐 Codificar contraseña
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        // 🟢 Asignar rol por defecto: RECEPCIONISTA
        usuario.setRol(Rol.RECEPCIONISTA);

        // 💾 Guardar usuario
        usuarioRepository.save(usuario);

        // 🎟️ Generar token JWT con rol incluido
        String token = jwtService.generateToken(
                usuario.getUsername(),
                Map.of("authorities", new String[]{"ROLE_" + usuario.getRol().name()})
        );

        return ResponseEntity.ok(Map.of("token", token));
    }

    // ✅ LOGIN con rol incluido
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> request) {
        // 🔐 Autenticar usuario
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.get("username"),
                        request.get("password")
                )
        );

        // 🔍 Obtener usuario completo
        Usuario usuario = usuarioRepository.findByUsername(request.get("username"));

        // 🔹 Crear claims con rol
        Map<String, Object> claims = Map.of(
                "authorities", new String[]{"ROLE_" + usuario.getRol().name()}
        );

        // 🔹 Generar token JWT con username y rol
        String token = jwtService.generateToken(usuario.getUsername(), claims);

        return ResponseEntity.ok(Map.of("token", token));
    }
}
