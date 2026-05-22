package com.ues.iccis.model;

/**
 *
 * @author edwin
 */
import java.util.ArrayList;
import java.util.List;

public class Facultad {

    private String nombre;
    private List<Curso> cursos;

    public Facultad(String nombre) {
        this.nombre = nombre;
        this.cursos = new ArrayList<>();
    }

    public void agregarCurso(Curso curso) {
        cursos.add(curso);
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public String getNombre() {
        return nombre;
    }
}
