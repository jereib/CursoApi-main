package com.duoc.cursosAPI.model;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.lang.reflect.Constructor;
import java.util.ArrayList;

public class Curso {


    // Not null es de la libreria de validation el cual verifica que el valor no sea nulo lo mismo con
    // not blanc que verifica que no este vacio o con espacios

    // Su id
    @NotNull(message = "No puedes enviar el dato id nulo")
    private Integer id;

    // el nombre del curso
    @NotNull(message = "No puedes enviar el dato nombre nulo ")
    @NotBlank(message = "No puedes enviar el dato nombre vacio")
    private String nombre;

    // el nombre del docente
    @NotNull(message = "No puedes enviar el dato docente nulo ")
    @NotBlank(message = "No puedes enviar el dato docente vacio")
    private String docente;

    // las cantidad de horas del curso
    @NotNull(message = "No puedes enviar el dato cantidad de horas nulo")
    private Integer cantidadHoras;

    public Curso() {

    }

    public Curso(Integer id, String nombre, String docente, Integer cantidadHoras) {

        this.id = id;
        this.nombre = nombre;
        this.docente = docente;
        this.cantidadHoras = cantidadHoras;

    }


    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocente() {
        return docente;
    }

    public Integer getCantidadHoras() {
        return cantidadHoras;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    public void setCantidadHoras(Integer cantidadHoras) {
        this.cantidadHoras = cantidadHoras;
    }
}
