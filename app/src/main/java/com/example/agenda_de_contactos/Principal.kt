package com.example.Agenda_de_Contactos.com.example.agenda_de_contactos

fun main()
{
    val  Directorio = Agenda();
    var opcion: Int

    do {
        println("\n--- Agenda ---")
        println("1. Agregar nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opcion: ")

        opcion = readln().toIntOrNull() ?: -0

        when (opcion) {
            1 -> {
                print("Ingresa el nombre: ")
                val nombre = readln()
                print("Ingresa el número de teléfono: ")
                val telefono = readln()
                Directorio.agregarContacto(nombre, telefono)
                println("Contacto agregado ")
            }
            2 -> {
                Directorio.todosloscontactos()
            }
            3 -> {
                print("Ingresa el nombre a buscar: ")
                val nombre = readln()
                val contacto = Directorio.Buscar(nombre)
                if (contacto != null) {
                    println("Contacto encontrado: ${contacto.nombre} - ${contacto.telefono}")
                } else {
                    println("No se encontró el contacto.")
                }
            }
            4 -> {
                println("Saliendo.... \n ¡Hasta luego!")
            }
            else -> {
                println("Opción no válida, intenta de nuevo.")
            }
        }

    } while (opcion != 4)

}