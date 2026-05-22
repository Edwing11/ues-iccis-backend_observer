/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.iccis.model;

/**
 *
 * @author edwin
 */
import com.ues.iccis.exception.ProfesorConProyectoException;

public class Profesor extends Persona {

    private ProyectoICCIS proyecto;

    public Profesor(
            String id,
            String nombre,
            String correo
    ) {

        super(id, nombre, correo);
    }

    public ProyectoICCIS getProyecto() {
        return proyecto;
    }

    public void asignarProyecto(
            ProyectoICCIS proyecto
    ) {

        if (this.proyecto != null) {

            throw new ProfesorConProyectoException(   "El profesor ya tiene un proyecto asignado" );
        }

        this.proyecto = proyecto;
    }

    @Override
    public String toString() {

        return "Profesor{" +
                "nombre='" + nombre + '\'' +
                '}';
    }
}
