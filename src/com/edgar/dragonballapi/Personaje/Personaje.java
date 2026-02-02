package com.edgar.dragonballapi.Personaje;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class Personaje {

    @SerializedName("name")
    private String nombre;
    private int ki;
    private int maxki;
    private String raza;
    private String genero;
    private String descripcion;
    private String afiliacion;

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
                "nombre='" + nombre +
                '}';
    }
}
