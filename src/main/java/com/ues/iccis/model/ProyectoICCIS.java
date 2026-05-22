package com.ues.iccis.model;

/**
 *
 * @author edwin
 */
import com.ues.iccis.observer.Observable;
import com.ues.iccis.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class ProyectoICCIS implements Observable {

    private String nombre;
    private boolean activo;
    private Profesor profesor;
    private List<Evaluacion> evaluaciones;
    private List<Observer> observers;

    public ProyectoICCIS(String nombre, Profesor profesor ) {
        this.nombre = nombre;
        this.profesor = profesor;
        this.activo = true;
        this.evaluaciones = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public void agregarEvaluacion( Evaluacion evaluacion ) {
        evaluaciones.add(evaluacion);
        notificarObservers();
    }

    public List<Evaluacion> getEvaluaciones() {
        return evaluaciones;
    }

    public boolean isActivo() {
        return activo;
    }

    public void cerrarProyecto() {

        this.activo = false;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    @Override
    public void agregarObserver( Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removerObserver(Observer observer ) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers() {

        for (Observer observer : observers) {
            observer.actualizar();
        }
    }
}
