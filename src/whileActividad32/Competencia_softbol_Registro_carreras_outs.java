package whileActividad32;

import java.util.Scanner;

public class Competencia_softbol_Registro_carreras_outs {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String registroCarreras = "";
        String registroOuts = "";
        String nombreEquipo1;
        String nombreEquipo2;
        int cantidadCarrerasEquipo1 = 0;
        int cantidadCarrerasEquipo2 = 0;
        int cantidadOutsEquipo1 = 0;
        int cantidadOutsEquipo2 = 0;

        System.out.println("Sistema de control de Competencia de Softbol – Registro de carreras y outs");
        System.out.println("Ingrese el nombre del equipo #1: ");
        nombreEquipo1 = scanner.nextLine();
        System.out.println("Ingrese el nombre del equipo #2: ");
        nombreEquipo2 = scanner.nextLine();

        System.out.println("Ingrese 1 para: Registro de carreras");
        System.out.println("Ingrese 2 para: Registro de outs");
        int respuestaMenu = scanner.nextInt();

        switch (respuestaMenu) {
            case 1:
                System.out.println("Registro de carreras");
                while (!registroCarreras.equals("exit")) {
                    System.out.println("¿Qué equipo completó una carrera?");
                    System.out.println("Ingrese 1 para equipo #1: " + nombreEquipo1);
                    System.out.println("Ingrese 2 para equipo #2: " + nombreEquipo2);
                    int equipoCarrera = scanner.nextInt();

                    if (equipoCarrera == 1) {
                        cantidadCarrerasEquipo1++;
                    } else if (equipoCarrera == 2) {
                        cantidadCarrerasEquipo2++;
                    }

                    System.out.println("¿Desea registrar otra carrera?");
                    System.out.println("Para sí: ingrese 'si'");
                    System.out.println("Para no: ingrese 'exit'");
                    scanner.nextLine(); 
                    registroCarreras = scanner.nextLine();

                    if (registroCarreras.equals("exit")) {
                        System.out.println("Resultado actual:");
                        System.out.println("Carreras equipo #1 " + nombreEquipo1 + ": " + cantidadCarrerasEquipo1);
                        System.out.println("Carreras equipo #2 " + nombreEquipo2 + ": " + cantidadCarrerasEquipo2);
                    }
                }
                break;

            case 2:
                System.out.println("Registro de outs");
                while (!registroOuts.equals("exit")) {
                    System.out.println("¿Qué equipo obtuvo un out?");
                    System.out.println("Ingrese 1 para equipo #1: " + nombreEquipo1);
                    System.out.println("Ingrese 2 para equipo #2: " + nombreEquipo2);
                    int equipoOut = scanner.nextInt();

                    if (equipoOut == 1) {
                        cantidadOutsEquipo1++;
                    } else if (equipoOut == 2) {
                        cantidadOutsEquipo2++;
                    }

                    System.out.println("¿Desea registrar otro out?");
                    System.out.println("Para sí: ingrese 'si'");
                    System.out.println("Para no: ingrese 'exit'");
                    scanner.nextLine(); // limpiar buffer
                    registroOuts = scanner.nextLine();

                    if (registroOuts.equals("exit")) {
                        System.out.println("Resultado actual:");
                        System.out.println("Outs equipo #1 " + nombreEquipo1 + ": " + cantidadOutsEquipo1);
                        System.out.println("Outs equipo #2 " + nombreEquipo2 + ": " + cantidadOutsEquipo2);
                    }
                }
                break;

            default:
                System.out.println("Opción no válida.");
        }

    
    }
}