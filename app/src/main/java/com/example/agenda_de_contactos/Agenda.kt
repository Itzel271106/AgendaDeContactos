package com.example.Agenda_de_Contactos.com.example.agenda_de_contactos

class Agenda
{
    private val contactos = mutableListOf<Contacto>();

    fun agregarContacto(nombre: String, telefono:String)
    {
        val nuevoContacto = Contacto(nombre, telefono);
        contactos.add(nuevoContacto);

        println("Nuevo contacto agregado : $nombre -$telefono")

    }

    fun todosloscontactos()
    {
        if (contactos.isEmpty()) {
            println("No hay contactos guardados.")
        } else {
            println("Lista de contactos:")
            contactos.forEach { c ->
                println("Nombre: ${c.nombre}, Tel: ${c.telefono}")
            }
        }
    }

    fun Buscar(nombre: String): Contacto?
    {
        for (c in contactos)
        {
            if (c.nombre.equals(nombre, ignoreCase = true))
            {
                return c;
            }
        }
        return null;
    }
}