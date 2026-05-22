/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.iccis.model;

/**
 *
 * @author edwin
 */
import java.util.ArrayList;
import java.util.List;

public class Estudiante extends Persona {

    private String pais;

    private List<Curso> cursos;

    public Estudiante(
            String id,
            String nombre,
            String correo,
            String pais
    ) {

        super(id, nombre, correo);

        this.pais = pais;

        this.cursos = new ArrayList<>();
    }

    public String getPais() {
        return pais;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void agregarCurso(Curso curso) {
        cursos.add(curso);
    }

    @Override
    public String toString() {

        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", pais='" + pais + '\'' +
                '}';
    }
}
