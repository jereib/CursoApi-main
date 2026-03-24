package com.duoc.cursosAPI.controller;

import com.duoc.cursosAPI.model.Curso;
import com.duoc.cursosAPI.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Le dicemos que es una clase de controlador que con REST es una que recibe por medio http
@RestController

// La pagina de inicio de la api
@RequestMapping("/api/cursos")
public class CursoController {

    // instancia del servicio
    private final CursoService cursoService;

    // inyectar mediante el constructor
    public CursoController(CursoService cursoService) {

        this.cursoService = cursoService;
    }


    // obtener los cursos
    @GetMapping
    public List<Curso> listarCursos() {

        return cursoService.obtenerCursos();

    }

    // obtener las modalidades
    @GetMapping("/modalidades")
    public String[] listarModalidades() {

        return cursoService.obtenerModalidades();

    }


    @PostMapping
    public Curso guardarCurso(@Valid @RequestBody Curso curso) {

        // valid es para que haga la validacion antes de poner los datos
        return cursoService.guardarCurso(curso);

    }

}
