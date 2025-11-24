package com.embrollo.backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BackendApplication

fun main(args: Array<String>) {
	// Iniciamos la aplicación
	runApplication<BackendApplication>(*args)

	// Imprimimos el link de Swagger en la consola con un formato visible
	println("\n----------------------------------------------------------")
	println("\t🚀 API INICIADA CORRECTAMENTE")
	println("\t📄 Swagger UI: http://localhost:8080/swagger-ui/index.html")
	println("----------------------------------------------------------\n")
}