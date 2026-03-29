package whileActividad32;

import java.util.Scanner;

public class Competencia_cricket_registro_carreras_wickets {

	public static void main(String[] args) {
		
		// 32. Competencia de cricket – Registro de carreras y wickets
		//En un torneo escolar de cricket, cada vez que un equipo logra una carrera o un
		//jugador es eliminado (wicket), el sistema lo registra. La acción se repite mientras el partido
		//esté en curso. Cuando se completan las entradas reglamentarias, el ciclo se detiene. Este
		//caso conecta la programación con la gestión de estadísticas en deportes colectivos de larga Duración.

		Scanner scanner = new Scanner(System.in);
		
		 String registroCarrera;
		 String nombreEquipo1; 
		 String nombreEquipo2;
		 int cantidadCarrerasEquipo1 = 0;
		 int cantidadCarrerasEquipo2 = 0;
		 int cantidadCarrerasEquipo1actual = 0;
		 int cantidadCarrerasEquipo2actual = 0;
		 
		 int cantidadWicketsEquipo1 = 0;
		 int cantidadWicketsEquipo2 = 0;
		 

		 
		String registroCarreras = "";
		String registroWickets = "";
		 
		System.out.println("Sistem de control de Competencia de cricket – Registro de carreras y wickets");
		System.out.println("Ingrese el nombre del equipo # 1 "); 
		nombreEquipo1 = scanner.nextLine();
		System.out.println("Ingrese el nombre del equipo # 2 "); 
		nombreEquipo2 = scanner.nextLine();
		System.out.println("Ingrese 1 para : Registro de carreras");
		System.out.println("Ingrese 2 para :Registro de  wickets ");
		int respuestaMenu = scanner.nextInt();
		
		switch(respuestaMenu) {
		case 1:
			System.out.println("Registro de carreras ");
			while (!registroCarreras.equals("exit")) {
				System.out.println("cual equipo logró compleatar una carrera");
				System.out.println("Ingrese 1 para Equipo 1 :" + nombreEquipo1);
				System.out.println("Ingrese 2 para Equipo 2 :" + nombreEquipo2);
				int equipoCompletaCarrera = scanner.nextInt();
				
				if (equipoCompletaCarrera == 1) {
					cantidadCarrerasEquipo1++;
				}else if (equipoCompletaCarrera == 2) {
					cantidadCarrerasEquipo2++;
				}
				System.out.println("¿Desea registrar otra carrera? ");
				System.out.println("Para si: ingrese la palabra: si ");
				System.out.println("Para no: ingrese la palabra: exit ");
				scanner.nextLine();	
				registroCarreras = scanner.nextLine();			
				if (registroCarreras.equals("exit")) {
					System.out.println("Resultado actual");
					System.out.println("Cantidad carreras equipo #1 "+ nombreEquipo1 + ": " + cantidadCarrerasEquipo1 );
					
					System.out.println("Cantidad carreras equipo #2 "+ nombreEquipo2 + ": " + cantidadCarrerasEquipo2 );
				
				}
			}break;
			
		case 2: 
			System.out.println("Registro de wickets ");
			while(!registroWickets.equals("exit")) {
			System.out.println("cual equipo logró obtuvo un wicket");
			System.out.println("Ingrese 1 para Equipo 1 :" + nombreEquipo1);
			System.out.println("Ingrese 2 para Equipo 2 :" + nombreEquipo2);
			int equipoObtenerWicket = scanner.nextInt();
			if (equipoObtenerWicket == 1) {
				cantidadWicketsEquipo1++;
			}else if (equipoObtenerWicket == 2) {
				cantidadWicketsEquipo2++;
			}
			scanner.nextLine();
			System.out.println("¿Desea registrar otro wicket? ");
			System.out.println("Para si: ingrese la palabra: si ");
			System.out.println("Para no: ingrese la palabra: exit ");
			registroWickets = scanner.nextLine();	
			if (registroWickets.equals("exit")) {
				System.out.println("Resultado actual");
				System.out.println("Cantidad carreras equipo #1 "+ nombreEquipo1 + ": " + cantidadWicketsEquipo1);
				
				System.out.println("Cantidad carreras equipo #2 "+ nombreEquipo2 + ": " + cantidadWicketsEquipo2);
				
				
			}
		}
		}
	}

}
