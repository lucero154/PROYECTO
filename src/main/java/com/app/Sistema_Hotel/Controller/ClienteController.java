package com.app.Sistema_Hotel.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.app.Sistema_Hotel.Model.Cliente;
import com.app.Sistema_Hotel.Service.ClienteService;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ExampleObject;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Clientes", description = "Endpoints para la gestión de clientes del sistema hotel")
public class ClienteController {

    @Autowired
    private ClienteService service;

    // 🔹 GET: LISTAR CLIENTES
    @Operation(
        summary = "Obtiene la lista completa de clientes",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Lista de clientes retornada exitosamente",
                content = @Content(
                    schema = @Schema(implementation = Cliente.class),
                    examples = @ExampleObject(
                        value = "[{\"id\":1,\"nombre\":\"Juan Pérez\",\"dni\":\"12345678\",\"telefono\":\"987654321\",\"email\":\"juan@gmail.com\",\"direccion\":\"Av. Lima 123\"}]"
                    )
                )
            )
        }
    )
    @GetMapping
    public List<Cliente> listarTodos() {
        return service.listar();
    }

    // 🔹 GET: BUSCAR CLIENTE POR ID (OPCIONAL)
    @Operation(
        summary = "Busca un cliente por ID",
        responses = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
        }
    )
    @GetMapping("/{id}")
    public Cliente obtenerPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    // 🔹 POST: CREAR CLIENTE
    @Operation(
        summary = "Registra un nuevo cliente",
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Cliente creado exitosamente",
                content = @Content(
                    schema = @Schema(implementation = Cliente.class),
                    examples = @ExampleObject(
                        value = "{\"nombre\":\"Carlos López\",\"dni\":\"98765432\",\"telefono\":\"912345678\",\"email\":\"carlos@gmail.com\",\"direccion\":\"Jr. Cusco 500\"}"
                    )
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Datos inválidos enviados",
                content = @Content(
                    examples = @ExampleObject(
                        value = "{\"status\":400, \"message\":\"El DNI debe contener 8 dígitos\"}"
                    )
                )
            )
        }
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente crear(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Objeto Cliente a registrar",
            content = @Content(
                schema = @Schema(implementation = Cliente.class),
                examples = @ExampleObject(
                    value = "{\"nombre\":\"María Torres\",\"dni\":\"11223344\",\"telefono\":\"955123456\",\"email\":\"maria@gmail.com\",\"direccion\":\"Av. Los Olivos 200\"}"
                )
            )
        )
        @RequestBody Cliente cliente
    ) {
        return service.guardar(cliente);
    }

    // 🔹 PUT: ACTUALIZAR CLIENTE
    /*@Operation(
        summary = "Actualiza los datos de un cliente",
        responses = {
            @ApiResponse(responseCode = "200", description = "Cliente actualizado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
        }
    )
    @PutMapping("/{id}")
    public Cliente actualizar(
        @PathVariable Integer id,
        @RequestBody Cliente cliente
    ) {
        return service.actualizar(id, cliente);
    }

    // 🔹 DELETE: ELIMINAR CLIENTE
    @Operation(
        summary = "Elimina un cliente por su ID",
        responses = {
            @ApiResponse(responseCode = "204", description = "Cliente eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
        }
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }*/
}
