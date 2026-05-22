package com.ues.iccis.observer;

/**
 *
 * @author edwin
 */
import com.ues.iccis.model.Evaluacion;
import com.ues.iccis.model.ProyectoICCIS;

public class ProyectoObserver implements Observer {

    private ProyectoICCIS proyecto;

    public ProyectoObserver(ProyectoICCIS proyecto) {
        this.proyecto = proyecto;
    }

    @Override
    public void actualizar() {

        int malas = 0;
        int total = proyecto.getEvaluaciones().size();

        for (Evaluacion evaluacion : proyecto.getEvaluaciones()) {
            if (evaluacion.getNota() < 70) {
                malas++;
            }
        }

        if (total > 0) {
            double porcentaje = (malas * 100.0) / total;
            System.out.println(  "Porcentaje notas bajas: " + porcentaje + "%");

            if (porcentaje >= 50) {
                proyecto.cerrarProyecto();
                System.out.println( "Proyecto cerrado automáticamente.");
            }
        }
    }
}
