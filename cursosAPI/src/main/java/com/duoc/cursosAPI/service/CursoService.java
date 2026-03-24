package com.duoc.cursosAPI.service;

import com.duoc.cursosAPI.model.Curso;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// Definimos que esta clase sera la encargada de la clase
@Service
public class CursoService {

    private List<Curso> listarCursos = new ArrayList<>();

    private String[] modalidades = {"Presencial","Online","Hibrido"};

    public CursoService() {
        // cargamos los datos de manera manual
        listarCursos.add(new Curso(1, "Curso1", "Brayan", 20));
        listarCursos.add(new Curso(2, "Curso2", "Nacho", 100));
        listarCursos.add(new Curso(3, "Curso3", "Vicente", 200));



    }

    // Diferentes servicios de la api

    // get
    public List<Curso> obtenerCursos() {

        return listarCursos;

    }

    public String[] obtenerModalidades() {

        return modalidades;

    }

    // post

    public Curso guardarCurso(Curso curso) {

        listarCursos.add(curso);
        return curso;
    }


}
