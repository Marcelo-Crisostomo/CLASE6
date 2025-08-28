// ✅ Función que valida un correo electrónico
// Devuelve un Result<String> que representa éxito o error lógico
fun validarEmail(email: String): Result<String> {

    // Verificamos si el correo contiene al menos un "@" y un "."
    return if (email.contains("@") && email.contains(".")) {

        // Si pasa la validación mínima, devolvemos un resultado exitoso
        Result.success(email)

    } else {
        // Si no pasa la validación, devolvemos un error controlado
        Result.failure(Exception("Formato de correo inválido"))
    }
}

// 🧪 Función principal
fun main() {
    // Mostramos mensaje al usuario
    println("📧 Ingrese su correo electrónico:")

    // Leemos lo que escribió el usuario (puede ser null)
    // Si es null, usamos cadena vacía para evitar errores
    val correo = readLine() ?: ""

    // Llamamos a la función validarEmail, que retorna un Result
    // Luego manejamos el resultado de forma segura y funcional

    validarEmail(correo)
        .onSuccess { println("✅ Correo válido: $it") }         // Si fue exitoso, mostramos el correo
        .onFailure { println("❌ Error: ${it.message}") }       // Si falló, mostramos el mensaje del error

    // Fin del programa
}
