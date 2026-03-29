package whileActividad32;

import java.util.Scanner;

public class Competencia_motocross_registro_vueltas_pista {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String registroVueltas = "";
        String nombreCompetidor1;
        String nombreCompetidor2;
        int cantidadVueltasCompetidor1 = 0;
        int cantidadVueltasCompetidor2 = 0;

        System.out.println("Sistema de control de Competencia de Motocross – Registro de vueltas");
        System.out.println("Ingrese el nombre del competidor #1: ");
        nombreCompetidor1 = scanner.nextLine();
        System.out.println("Ingrese el nombre del competidor #2: ");
        nombreCompetidor2 = scanner.nextLine();

        while (!registroVueltas.equals("exit")) {
            System.out.println("¿Qué competidor completó una vuelta?");
            System.out.println("Ingrese 1 para competidor #1: " + nombreCompetidor1);
            System.out.println("Ingrese 2 para competidor #2: " + nombreCompetidor2);
            int competidorVuelta = scanner.nextInt();

            if (competidorVuelta == 1) {
                cantidadVueltasCompetidor1++;
            } else if (competidorVuelta == 2) {
                cantidadVueltasCompetidor2++;
            }

            System.out.println("¿Desea registrar otra vuelta?");
            System.out.println("Para sí: ingrese la palabra 'si'");
            System.out.println("Para no: ingrese la palabra 'exit'");
            scanner.nextLine(); 
            registroVueltas = scanner.nextLine();

            if (registroVueltas.equals("exit")) {
                System.out.println("Resultado final:");
                System.out.println("Cantidad de vueltas competidor #1 " + nombreCompetidor1 + ": " + cantidadVueltasCompetidor1);
                System.out.println("Cantidad de vueltas competidor #2 " + nombreCompetidor2 + ": " + cantidadVueltasCompetidor2);
            }
        }

        scanner.close();
    }
}