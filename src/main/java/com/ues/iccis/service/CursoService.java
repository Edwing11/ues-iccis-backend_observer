package com.ues.iccis.service;

/**
 *
 * @author edwin
 */
import com.ues.iccis.model.Curso;
import com.ues.iccis.model.Estudiante;

public class CursoService {

    public void inscribirEstudiante( Curso curso,Estudiante estudiante) {
        curso.agregarEstudiante(estudiante);
        System.out.println( "Estudiante inscrito correctamente." );
    }
}
