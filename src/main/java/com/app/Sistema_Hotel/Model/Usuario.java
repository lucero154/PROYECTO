package com.app.Sistema_Hotel.Model;

import jakarta.persistence.*;
@Entity
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_usuario;
	
    private String username;
    private String password;

@Enumerated(EnumType.STRING)
    private Rol rol;

// 🔹 Constructor vacío (OBLIGATORIO para JPA)
    public Usuario() {
    }

 // 🔹 Constructor útil para registro
    public Usuario(String username, String password, Rol rol) {
        this.username = username;
        this.password = password;
        this.rol = rol;
    }    

    // Getter y Setter
	public Integer getId_usuario() {
		return id_usuario;
	}
	public void setId_usuario(Integer id_usuario) {
		this.id_usuario = id_usuario;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Rol getRol() {
		return rol;
	}
	public void setRol(Rol rol) {
		this.rol = rol;
	}
    
}
