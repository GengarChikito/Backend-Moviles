package com.embrollo.backend.controller

// IMPORTS CORREGIDOS: Ya no usamos 'com.example', sino tu paquete real
import com.embrollo.backend.model.Usuario
import com.embrollo.backend.service.UsuarioService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

// DTO para el login (simple clase de datos para recibir el JSON)
data class LoginRequest(val correo: String, val clave: String)

@RestController
@RequestMapping("/api/usuarios")
class UsuarioController(private val usuarioService: UsuarioService) {

    // GET: http://localhost:8080/api/usuarios
    @GetMapping
    fun obtenerTodos(): List<Usuario> {
        return usuarioService.listarUsuarios()
    }

    // POST: http://localhost:8080/api/usuarios/registro
    @PostMapping("/registro")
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
    fun login(@RequestBody loginRequest: LoginRequest): ResponseEntity<Any> {
        val usuario = usuarioService.login(loginRequest.correo, loginRequest.clave)
        return if (usuario != null) {
            ResponseEntity.ok(usuario)
        } else {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(mapOf("mensaje" to "Credenciales incorrectas"))
        }
    }
}