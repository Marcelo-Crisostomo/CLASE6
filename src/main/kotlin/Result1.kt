// Función que simula la descarga de un archivo desde una URL
fun descargarArchivo(url: String): Result<String> {
    return if (url.isBlank()) {
        // Si la URL está vacía, devuelve un error
        Result.failure(Exception("La URL no puede estar vacía"))
    } else if (!url.startsWith("http")) {
        // Si no comienza con "http", también es inválida
        Result.failure(Exception("La URL debe comenzar con http o https"))
    } else {
        // Si todo está bien, devuelve un resultado exitoso
        Result.success("📂 Archivo descargado correctamente desde: $url")
    }
}

fun main() {
    println("🪙 Bienvenido al simulador de descarga")
    print("👉 Ingresa la URL del archivo: ")

    val entradaUsuario = readLine() ?: ""

    val resultado = descargarArchivo(entradaUsuario)

    // Manejo del resultado usando Result
    resultado
        .onSuccess { mensaje ->
            println("✅ Éxito: $mensaje")
        }
        .onFailure { error ->
            println("❌ Error al descargar: ${error.message}")
        }

    println("🧾 Fin del programa")
}
