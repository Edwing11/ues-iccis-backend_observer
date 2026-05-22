package com.ues.iccis.service;

/**
 *
 * @author edwin
 */
import com.ues.iccis.model.Estudiante;
import com.ues.iccis.model.Evaluacion;
import com.ues.iccis.model.ProyectoICCIS;

public class EvaluacionService {
    public Evaluacion registrarEvaluacion(
            Estudiante estudiante,
            double nota,
            ProyectoICCIS proyecto
    ) {

        Evaluacion evaluacion =  new Evaluacion(
                        estudiante,
                        nota,
                        proyecto
                );

        proyecto.agregarEvaluacion(evaluacion);

        return evaluacion;
    }
}
