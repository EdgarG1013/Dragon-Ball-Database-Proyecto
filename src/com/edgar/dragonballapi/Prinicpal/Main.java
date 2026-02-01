package com.edgar.dragonballapi.Prinicpal;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int Opcion;


        do {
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

                    break;

                case 2:

                    break;

                case 4:

                    break;

                case 5:

                    break;

                case 6:

                    break;

            }

        } while (Opcion != 6);


    }

}
