package com.ues.iccis;

/**
 *
 * @author edwin
 */
import com.ues.iccis.model.*;
import com.ues.iccis.observer.ProyectoObserver;
import com.ues.iccis.service.CursoService;
import com.ues.iccis.service.EvaluacionService;
import com.ues.iccis.service.ProyectoService;

public class SistemaAcademicoUES {

    public static void main(String[] args) {

        Profesor profesor = new Profesor(
                        "1",
                        "Carlos Perez",
                        "carlos@ues.edu"
                );

        ProyectoService proyectoService = new ProyectoService();

        ProyectoICCIS proyecto = proyectoService.crearProyecto( "Proyecto Amazonía",profesor);

        ProyectoObserver observer = new ProyectoObserver(proyecto);

        proyecto.agregarObserver(observer);

        Curso curso = new Curso( "PDSF01",  "Patrones de Diseño",profesor);

        Estudiante estudiante1 = new Estudiante(
                        "E1",
                        "Ana",
                        "ana@mail.com",
                        "Colombia"
                );

        Estudiante estudiante2 = new Estudiante(
                        "E2",
                        "Luis",
                        "luis@mail.com",
                        "Perú"
                );

        CursoService cursoService = new CursoService();

        cursoService.inscribirEstudiante( curso, estudiante1);

        cursoService.inscribirEstudiante(curso,estudiante2);

        EvaluacionService evaluacionService = new EvaluacionService();

        evaluacionService.registrarEvaluacion( estudiante1,60,proyecto);

        evaluacionService.registrarEvaluacion( estudiante2, 50, proyecto);

        System.out.println( "Estado proyecto: "
                        + (proyecto.isActivo()
                        ? "ACTIVO"
                        : "CERRADO")
        );
    }
}
