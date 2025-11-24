package com.embrollo.backend.controller

import com.embrollo.backend.model.Usuario
import com.embrollo.backend.service.UsuarioService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

// DTO para el login
data class LoginRequest(val correo: String, val clave: String)

@RestController
@RequestMapping("/api/usuarios")
// 1. Agregamos @Tag para agrupar estos endpoints en la documentación
@Tag(name = "Usuarios", description = "Operaciones de autenticación y gestión de usuarios")
class UsuarioController(private val usuarioService: UsuarioService) {

    // GET: http://localhost:8080/api/usuarios
    @GetMapping
    // 2. Agregamos @Operation para describir qué hace este endpoint
    @Operation(summary = "Listar usuarios", description = "Obtiene la lista completa de usuarios registrados")
    fun obtenerTodos(): List<Usuario> {
        return usuarioService.listarUsuarios()
    }

    // POST: http://localhost:8080/api/usuarios/registro
    @PostMapping("/registro")
    @Operation(summary = "Registrar usuario", description = "Crea un nuevo usuario en la base de datos")
    fun registrar(@RequestBody usuario: Usuario): ResponseEntity<Any> {
        return try {
            val nuevoUsuario = usuarioService.registrarUsuario(usuario)
            ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario)
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mapOf("mensaje" to e.message))
        }
    }

    // POST: http://localhost:8080/api/usuarios/login
    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", description = "Verifica correo y contraseña")
    fun login(@RequestBody loginRequest: LoginRequest): ResponseEntity<Any> {
        val usuario = usuarioService.login(loginRequest.correo, loginRequest.clave)
        return if (usuario != null) {
            ResponseEntity.ok(usuario)
        } else {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(mapOf("mensaje" to "Credenciales incorrectas"))
        }
    }
}