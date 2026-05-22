package com.ues.iccis.service;

/**
 *
 * @author edwin
 */
import com.ues.iccis.model.Profesor;
import com.ues.iccis.model.ProyectoICCIS;

public class ProyectoService {

    public ProyectoICCIS crearProyecto(String nombre,Profesor profesor) {
        ProyectoICCIS proyecto = new ProyectoICCIS(nombre, profesor);
        profesor.asignarProyecto(proyecto);
        return proyecto;
    }
}
