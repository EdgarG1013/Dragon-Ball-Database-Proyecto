package com.edgar.dragonballapi.Busqueda;

import java.util.Scanner;

public class BuscarPorFiltro {

    public String buscarPorNombre() {

        // Se pide el ID al Usuario
        Scanner entrada = new Scanner(System.in);
        System.out.println("------------------------------------------");
        System.out.println(" Ingresa el Nombre del personaje ");
        System.out.println("------------------------------------------");

        String name = "?name=" + entrada.nextLine();

        return name;
    }

    public String buscarPorRaza() {

        // Se pide el ID al Usuario
        Scanner entrada = new Scanner(System.in);
        System.out.println("------------------------------------------");
        System.out.println("   Ingresa la Raza del personaje   ");
        System.out.println("------------------------------------------");
        System.out.println(" (Human,Saiyan,Namekian,Majin,Frieza Race,Android ");
        System.out.println(" ,Jiren Race,God,Angel,Evil,Nucleico,Nucleico benigno,Unknown)");
        System.out.println("------------------------------------------");

        String race = "?race=" + entrada.nextLine();

        return race;
    }

    public String buscarPorTransformacion() {

        // Se pide el ID al Usuario
        Scanner entrada = new Scanner(System.in);
        System.out.println("------------------------------------------");
        System.out.println(" Ingresa el ID del personaje ");
        System.out.println("------------------------------------------");

        String transfor = "?race=" + entrada.nextLine();

        return transfor;
    }


}

