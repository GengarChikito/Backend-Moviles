package com.embrollo.backend.service

import com.embrollo.backend.model.Usuario
import com.embrollo.backend.repository.UsuarioRepository
import org.springframework.stereotype.Service

@Service
class UsuarioService(private val usuarioRepository: UsuarioRepository) {

    fun listarUsuarios(): List<Usuario> = usuarioRepository.findAll()

    fun registrarUsuario(usuario: Usuario): Usuario {
        if (usuarioRepository.existsByCorreo(usuario.correo)) {
            // Lanzamos una excepción genérica, podrías personalizarla
            throw RuntimeException("El correo ya está registrado")
        }
        return usuarioRepository.save(usuario)
    }

    fun login(correo: String, clave: String): Usuario? {
        val usuario = usuarioRepository.findByCorreo(correo)

        // Ahora Kotlin sabe que 'usuario' es de tipo Usuario?, por lo que reconoce '.clave'
        if (usuario != null && usuario.clave == clave) {
            return usuario
        }
        return null
    }

    fun obtenerPorId(id: Long): Usuario? = usuarioRepository.findById(id).orElse(null)
}