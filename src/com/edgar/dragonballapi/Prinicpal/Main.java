package com.edgar.dragonballapi.Prinicpal;
import com.edgar.dragonballapi.API.Conexion;
import com.edgar.dragonballapi.Busqueda.BucarPorID;
import com.edgar.dragonballapi.Busqueda.BuscarPorFiltro;
import com.edgar.dragonballapi.Personaje.Personaje;
import com.edgar.dragonballapi.Personaje.PersonajeDB;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner entrada = new Scanner(System.in);
        int Opcion;


        var BuscarporID = new BucarPorID();
        var BuscarPorFiltro = new BuscarPorFiltro();
        var Conexion = new Conexion();
        var Personaje = new Personaje();

        String json = Conexion.getJson();

        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();

        PersonajeDB personajeDB = gson.fromJson(json, PersonajeDB.class);
        Personaje miPersonajeDB = new Personaje(personajeDB);



        do {

            Conexion.ConexionHTTP();

            System.out.println("------------------------------------------");
            System.out.println("  Bienvenido a la DataBase de Dragon Ball ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. Busca el personaje por el ID ");
            System.out.println(" 2. Busca el personaje por el nombre");
            System.out.println(" 3. Busca el personaje por su raza");
            System.out.println(" 4. Busca la transformación del Personaje");
            System.out.println(" 5. Busca el planeta del personaje");
            System.out.println(" 6. Salir");
            System.out.println("------------------------------------------");

            Opcion = entrada.nextInt();

            switch (Opcion) {

                case 1:

                    // guardamos en el String id el retorno del id pero del metodo de BuscarPorID
                    String id = BuscarporID.buscarPoridPersonaje();
                    // Usamos el set de la variable dato de Conexion para poner ID que sale del metodo anterior
                    Conexion.setDato(id);

                    break;

                case 2:

                    // guardamos en el String id el retorno del nombre pero del metodo de BuscarPorID
                    String nombre = BuscarPorFiltro.buscarPorNombre();
                    // Usamos el set de la variable dato de Conexion para poner ID que sale del metodo anterior
                    Conexion.setDato(nombre);

                    break;

                case 3:

                    // guardamos en el String id el retorno de la raza pero del metodo de BuscarPorID
                    String raza = BuscarPorFiltro.buscarPorRaza();
                    // Usamos el set de la variable dato de Conexion para poner ID que sale del metodo anterior
                    Conexion.setDato(raza);

                    break;

                case 5:

                    break;

                case 6:

                    break;

            }

        } while (Opcion != 6);


    }

}
