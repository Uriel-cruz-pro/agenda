package com.example.hola_4a
// Función principal con menú
fun main() {
    val agenda = Agenda()
    var opcion: Int

    do {
        println("\n--- Mi Agenda ---")
        println("1. Aniadir nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opcion: ")

        opcion = readLine()?.toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                print("Ingresa el nombre: ")
                val nombre = readLine().orEmpty()
                print("Ingresa el teléfono: ")
                val telefono = readLine().orEmpty()
                agenda.agregarContacto(nombre, telefono)
            }
            2 -> agenda.Mostrar()
            3 -> {
                print(" Ingresa el nombre a buscar: ")
                val nombreBuscar = readLine().orEmpty()
                val resultado = agenda.Buscar(nombreBuscar)

                if (resultado != null) {
                    println("Contacto encontrado: ${resultado.nombre} - Teléfono: ${resultado.telefono}")
                } else {
                    println("No se encontro el contacto.")
                }
            }
            4 -> println(" Saliendo del programa... ¡Hasta luego!")
            else -> println(" Opción no válida, intenta de nuevo.")
        }
    } while (opcion != 4)
}