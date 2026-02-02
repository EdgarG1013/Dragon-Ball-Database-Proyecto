package com.edgar.dragonballapi.Busqueda;

import java.util.Scanner;

public class BucarPorID {

    public String buscarPoridPersonaje() {

        // Se pide el ID al Usuario
        Scanner entrada = new Scanner(System.in);
        System.out.println("------------------------------------------");
        System.out.println(" Ingresa el ID del personaje ");
        System.out.println("------------------------------------------");

        String id = "/" + entrada.nextLine();

        return id;
    }

}
