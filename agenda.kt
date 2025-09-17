package com.example.hola_4a

class Agenda {
    private val contactos=mutableListOf<contacto>()

    fun agregarContacto(nombre: String,telefono: String)
    {
        val nuevo=contacto(nombre,telefono)
        contactos.add(nuevo)
        println("contacto aniadido: ${nuevo.nombre} - ${nuevo.telefono}")

    }
    fun Mostrar()
    {
        if (contactos.isEmpty()){
            println("No hay contactos guardados:")
        }
        else
        {
            println("\n lista de contactos:")
            contactos.forEachIndexed { index, contacto ->
                println("${index + 1}.Nombre: ${contacto.nombre} - Telefono: ${contacto.telefono}")
            }
        }

    }
    fun Buscar(nombre: String):contacto?
    {
        return contactos.find()
        { it.nombre.equals(nombre,true)
        }
    }
}


