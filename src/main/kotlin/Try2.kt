import java.io.File
import java.io.FileNotFoundException

fun main() {
    println("📄 Ingrese el nombre del archivo a leer:")
    val nombreArchivo = readLine() ?: ""

    try {
        // Intenta leer el contenido del archivo (puede fallar si no existe)
        val contenido = File(nombreArchivo).readText()
        println("✅ Contenido del archivo:\n$contenido")

    } catch (e: FileNotFoundException) {
        // Se ejecuta si el archivo no existe
        println("❌ Error: El archivo no fue encontrado.")

    } catch (e: Exception) {
        // Cualquier otro error inesperado
        println("🚨 Error inesperado: ${e.message}")
    }
}
