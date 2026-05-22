/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.iccis.model;

/**
 *
 * @author edwin
 */
public class Evaluacion {

    private Estudiante estudiante;
    private double nota;
    private ProyectoICCIS proyecto;

    public Evaluacion(Estudiante estudiante, double nota, ProyectoICCIS proyecto) {
        this.estudiante = estudiante;
        this.nota = nota;
        this.proyecto = proyecto;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
        proyecto.notificarObservers();
    }
}
