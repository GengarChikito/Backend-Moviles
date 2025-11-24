package com.embrollo.backend.model

import jakarta.persistence.*

@Entity
@Table(name = "usuarios")
data class Usuario(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val nombre: String = "",

    @Column(nullable = false, unique = true)
    val correo: String = "",

    @Column(nullable = false)
    val clave: String = "",

    val telefono: String = "",

    val fotoPerfilUri: String? = null,

    // Guardaremos los géneros como String separado por comas, igual que en tu Android
    val generosFavoritos: String = "",

    val fechaRegistro: Long = System.currentTimeMillis()
)