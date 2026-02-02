package com.edgar.dragonballapi.Personaje;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class Personaje {

    private String nombre;
    private int ki;
    private int maxki;
    private String raza;
    private String genero;
    private String descripcion;
    private String afiliacion;

    public Personaje(PersonajeDB personajeDB) {

        this.nombre = personajeDB.name();
        this.ki = Integer.parseInt(personajeDB.ki());
        this.maxki = Integer.parseInt(personajeDB.maxKi());
        this.raza = personajeDB.race();
        this.genero = personajeDB.gender();
        this.descripcion = personajeDB.description();
        this.afiliacion = personajeDB.affiliation();
    }

    public Personaje() {

    }

    public String getNombre() {
        return nombre;
    }

    public int getKi() {
        return ki;
    }

    public int getMaxki() {
        return maxki;
    }

    public String getRaza() {
        return raza;
    }

    public String getGenero() {
        return genero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getAfiliacion() {
        return afiliacion;
    }

    @Override
    public String toString() {
        return "Personaje{" +
                "nombre='" + nombre + '\'' +
                ", ki=" + ki +
                ", maxki=" + maxki +
                ", raza='" + raza + '\'' +
                ", genero='" + genero + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", afiliacion='" + afiliacion + '\'' +
                '}';
    }
}
