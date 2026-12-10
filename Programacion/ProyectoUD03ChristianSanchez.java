package inicio;

import java.util.Random;
import java.util.Scanner;

public class ProyectoUD03ChristianSanchez {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
//		Llamada a escaner y random
		Scanner sc = new Scanner(System.in);
		Random rn = new Random();
		
		String textoPorcentaje = "%";
		String textoPunto = ".";
		
		
//		Variables menu
		int opcionMenu = 0;
		int controlMenu = 0;
		
		
//		Variables goles
		int golesValencia = 0;
		double porcentajeGolesValencia = 0;
		int golesVardrid = 0;
		double porcentajeGolesVardrid = 0;
		int golesPartidoValencia = 0;
		int golesPartidoVardrid = 0;
		int golesTotales = 0;
		double probabilidadGolValencia = 0;
		double probabilidadGolVardrid = 0;
		int randomGolValencia = 0;
		int randomGolVardrid = 0;
		
		
//		Variables tarjetas
		int tarjetaRojaValencia = 0;
		double porcentajeRojasValencia = 0;
		int tarjetaRojaVardrid = 0;
		double porcentajeRojasVardrid = 0;
		int tarjetaRojaPartidoValencia = 0;
		int tarjetaRojaPartidoVardrid = 0;
		int tarjetasRojasTotales = 0;
		double probabilidadTarjetaValencia = 0;
		double probabilidadTarjetaVardrid = 0;
		int randomRojasValencia = 0;
		int randomRojasVardrid = 0;
		
		
//		Variables victorias
		int victoriasValencia = 0;
		double porcentajeVictoriasValencia = 0;
		int victoriasVardrid = 0;
		double porcentajeVictoriasVardrid = 0;
		int empateEquipos = 0;
		int porcentajeEmpates = 0;
		int partidosTotales = 0;
		
		
//		Variables rachas
		double probabilidadRachaValencia = 0;
		double probabilidadRachaVardrid = 0;
		int randomRachaValencia = 0;
		int randomRachaVardrid = 0;
		int disparosRachaValencia = 0;
		int disparosRachaVardrid = 0;
		int disparosPartidoValencia = 0;
		int disparosPartidoVardrid = 0;
		int disparosValencia = 0;
		double porcentajeDisparosValencia = 0;
		int disparosVardrid = 0;
		double porcentajeDisparosVardrid = 0;
		int disparosTotales = 0;
		
		
//		Variables tiempo
		int tiempoPartido = 0;
		int minutosTotales = 0;
		
		
		while (controlMenu==0) {
			System.out.println("-".repeat(50));
			System.out.println("Opción 1: Calcular probabilidad de gol de cada equipo");
			System.out.println("Opción 2: Calcular probabilidad de buena dinámica de cada equipo");
			System.out.println("Opción 3: Calcular probabilidad de roja de cada equipo");
			System.out.println("Opción 4: Empieza el partido");
			System.out.println("Opción 5: Mostrar número de partidos ganados y % de victorias de ambos equipos");
			System.out.println("Opción 6: Mostrar número de disparos efectuados y % de disparo por cada equipo");
			System.out.println("Opción 7: Mostrar número de goles marcados y % de goles por partido de cada equipo");
			System.out.println("Opción 8: Mostrar número de tarjetas rojas de cada equipo y % de tarjetas rojas por partido");
			System.out.println("Opción 9: Mostrar número de minutos jugados en total");
			System.out.println("Opción 0: Salir del programa");
			System.out.println("Introduce la opción elegida");
			opcionMenu = Integer.parseInt(sc.nextLine());
		
		
		switch (opcionMenu) {
		
		
		case 1:
//			Generamos las probabilidades de gol
			probabilidadGolValencia = rn.nextInt(5,20);
			probabilidadGolVardrid = rn.nextInt(5,20);
			System.out.println("-".repeat(50));
			System.out.println("La probabilidad de gol por disparo del Valencia es del "+probabilidadGolValencia+"%");
			System.out.println("La probabilidad de gol por disparo del Vardrid es del "+probabilidadGolVardrid+"%");
			
			break;
			
		case 2:
//			Generamos las probabilidades de dinámica de equipo
			probabilidadRachaValencia = rn.nextInt(10,20);
			probabilidadRachaVardrid = rn.nextInt(10,20);
			System.out.println("-".repeat(50));
			System.out.println("La probabilidad de buena dinámica del Valencia es del "+probabilidadRachaValencia+"%");
			System.out.println("La probabilidad de buena dinámica del Vardrid es del "+probabilidadRachaVardrid+"%");
			
			break;
			
		case 3:
//			Generamos las probabilidades de tarjeta
			probabilidadTarjetaValencia = rn.nextInt(1,7);
			probabilidadTarjetaVardrid = rn.nextInt(1,7);
			System.out.println("-".repeat(50));
			System.out.println("La probabilidad de roja del Valencia es del "+probabilidadTarjetaValencia+"%");
			System.out.println("La probabilidad de roja del Vardrid es del "+probabilidadTarjetaVardrid+"%");
			
			break;
			
		case 4:
//			Reseteamos goles tiempo de partido y las tarjetas rojas antes de que empiece
			tiempoPartido = 0;
			golesPartidoValencia = 0;
			golesPartidoVardrid = 0;
			tarjetaRojaPartidoValencia = 0;
			tarjetaRojaPartidoVardrid = 0;
			
			
			
			while (tiempoPartido<90) {
//				Generamos nuevos randoms cada ciclo para evitar que no haya goles, rachas o rojas o que los haya constantemente
				tiempoPartido = tiempoPartido+5;
				randomRachaValencia = rn.nextInt(100);
				randomRojasValencia = rn.nextInt(100);
				randomRachaVardrid = rn.nextInt(100);
				randomRojasVardrid = rn.nextInt(100);
				System.out.println("-".repeat(50));
				System.out.println("Minuto "+tiempoPartido+" del partido");
				
//				Si hay racha del Valencia, se aplica la racha con número de disparos aleatorio
				if (randomRachaValencia <= probabilidadRachaValencia) {
					System.out.println("-".repeat(50));
					disparosRachaValencia = rn.nextInt(2,5);
					System.out.println("El Valencia está en buena dinámica y ha disparado "+disparosRachaValencia+" veces estos 5 minutos");
					for (int i = 1; i <= disparosRachaValencia; i++) {
						randomGolValencia = rn.nextInt(100);
						disparosPartidoValencia++;
						disparosValencia++;
						if (randomGolValencia <= probabilidadGolValencia) {
							golesPartidoValencia++;
							golesValencia++;
							System.out.println("Gol del Valencia C.F.");
						}
						else {
							System.out.println("Disparo fallado por el Valencia C.F.");
						}
					}
				}
//				Si no hay racha, simplemente dispara una vez
				else {
					randomGolValencia = rn.nextInt(100);
					if (randomGolValencia <= probabilidadGolValencia) {
						disparosPartidoValencia++;
						disparosValencia++;
						golesPartidoValencia++;
						golesValencia++;
						System.out.println("Gol del Valencia C.F.");
						
					}
					else {
						System.out.println("Disparo fallado por el Valencia C.F.");
					}
				}
//				Si hay racha del Vardrid, se aplica la racha con número de disparos aleatorio
				if (randomRachaVardrid <= probabilidadRachaVardrid) {
					System.out.println("-".repeat(50));
					disparosRachaVardrid = rn.nextInt(2,5);
					System.out.println("El Vardrid está en buena dinámica y ha disparado "+disparosRachaVardrid+" veces estos 5 minutos");
					for (int i = 1; i <= disparosRachaVardrid; i++) {
						randomGolVardrid = rn.nextInt(100);
						disparosPartidoVardrid++;
						disparosVardrid++;
						if (randomGolVardrid <= probabilidadGolVardrid) {
							golesPartidoVardrid++;
							golesVardrid++;
							System.out.println("Gol del VardridC.F.");
							
						}
						else {
							System.out.println("Disparo fallado por el Vardrid C.F.");
						}
					}
				}
//				Si no hay racha, simplemente se dispara una vez
				else {
					randomGolVardrid = rn.nextInt(100);
					if (randomGolVardrid <= probabilidadGolVardrid) {
						disparosPartidoVardrid++;
						disparosVardrid++;
						golesPartidoVardrid++;
						golesVardrid++;
						System.out.println("Gol del Vardrid C.F.");
						
					}
					else {
						System.out.println("Disparo fallado por el Vardrid C.F.");
					}
				}
//				Calculamos la tarjeta roja de último para no perjudicar tanto al equipo afectado (Ya que las tarjetas afectan a las probabilidades de gol y de buena dinámica del equipo)
				
				if (randomRojasValencia < probabilidadTarjetaValencia) {
					tarjetaRojaPartidoValencia++;
					tarjetaRojaValencia++;
					probabilidadGolValencia = probabilidadGolValencia / 1.1;
					probabilidadRachaValencia = probabilidadRachaValencia / 1.5;
					System.out.println("Expulsión para un jugador del Valencia C.F., las cosas se ponen cuesta arriba para el equipo del Vasco Aguirre");
				}
				
				if (randomRojasVardrid < probabilidadTarjetaVardrid) {
					tarjetaRojaPartidoVardrid++;
					tarjetaRojaVardrid++;
					probabilidadGolVardrid = probabilidadGolVardrid / 1.1;
					probabilidadRachaVardrid = probabilidadRachaVardrid / 1.5;
					System.out.println("Expulsión para un jugador del Vardrid C.F., las cosas se ponen cuesta arriba para el equipo de José Mourinho");
				}
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				
			}
			
			if (golesPartidoValencia<golesPartidoVardrid) {
				System.out.println("Victoria para el Vardrid C.F.");
				System.out.println("Valencia C.F. "+golesPartidoValencia+"-"+golesPartidoVardrid+" Vardrid C.F.");
				victoriasVardrid++;
			}
			else if (golesPartidoValencia>golesPartidoVardrid) {
				System.out.println("Victoria para el Valencia C.F.");
				System.out.println("Valencia C.F. "+golesPartidoValencia+"-"+golesPartidoVardrid+" Vardrid C.F.");
				victoriasValencia++;
			}
			else {
				System.out.println("Empate entre ambos equipos");
				System.out.println("Valencia C.F. "+golesPartidoValencia+"-"+golesPartidoVardrid+" Vardrid C.F.");
			}
			
			minutosTotales = minutosTotales+90;
			break;
		
		case 5:
//			Calculamos partidos totales y % de victorias/empates
			partidosTotales = victoriasValencia + victoriasVardrid + empateEquipos;
			porcentajeVictoriasValencia = (victoriasValencia*100)/partidosTotales;
			porcentajeVictoriasVardrid = (victoriasVardrid*100)/partidosTotales;
			porcentajeEmpates = (empateEquipos*100)/partidosTotales;
			
//			Creamos los Strings
			String textoVictoriasValencia = "- Partidos ganados por el Valencia ";
			String textoEmpates = "- Empates entre ambos equipos ";
			String textoVictoriaVardrid = "- Partidos ganados por el Vardrid ";
			String textoPorcentajeValencia = "- % ganados por el Valencia ";
			String textoPorcentjeEmpate = "- % empates entre ambos equipos ";
			String textoPorcentajeVardrid = "- % ganados por el Vardrid ";
			
			System.out.println("Partidos totales jugados: "+partidosTotales);
			System.out.println(textoPunto.repeat(100));
			System.out.println("Partidos ganados por cada equipo");
			System.out.printf("%-40s %-3s %n%-40s %-3s %n%-40s %-3s %n",textoVictoriasValencia,victoriasValencia,textoEmpates,empateEquipos,textoVictoriaVardrid,victoriasVardrid);
			System.out.println(textoPunto.repeat(100));
			System.out.println("Porcentajes de victoria de cada equipo");
			System.out.printf("%-40s %-5s %-1s %n%-40s %-5s %-1s %n%-40s %-5s %-1s %n",textoPorcentajeValencia,porcentajeVictoriasValencia,textoPorcentaje,textoPorcentjeEmpate,porcentajeEmpates,textoPorcentaje,textoPorcentajeVardrid,porcentajeVictoriasVardrid,textoPorcentaje);
			
			break;	

		case 6:
//			Calculamos partidos totales y % de victorias/empates
			disparosTotales = disparosValencia + disparosVardrid;
			porcentajeDisparosValencia = (disparosValencia*100)/disparosTotales;
			porcentajeDisparosVardrid = (disparosVardrid*100)/disparosTotales;
			
//			Creamos los Strings
			String textoDisparosValencia = "- Disparos efectuados por el Valencia ";
			String textoDisparosVardrid = "- Disparos efectuados por el Vardrid ";
			String textoPorcentajeDisparosValencia = "- % disparos por el Valencia ";
			String textoPorcentajeDisparosVardrid = "- % disparos por el Vardrid ";
			
			System.out.println("Disparos totales efectuados: "+disparosTotales);
			System.out.println(textoPunto.repeat(100));
			System.out.println("Disparos efectuados por ambos equipos");
			System.out.printf("%-40s %-3s %n%-40s %-3s %n",textoDisparosValencia,disparosValencia,textoDisparosVardrid,disparosVardrid);
			System.out.println(textoPunto.repeat(100));
			System.out.println("Porcentajes de disparo de cada equipo");
			System.out.printf("%-40s %-5s %-1s%n%-40s %-5s %-1s %n",textoPorcentajeDisparosValencia,porcentajeDisparosValencia,textoPorcentaje,textoPorcentajeDisparosVardrid,porcentajeDisparosVardrid,textoPorcentaje);
			
			break;	
			
			
		case 7:
//			Calculamos partidos totales y % de victorias/empates
			golesTotales = golesValencia + golesVardrid;
			porcentajeGolesValencia = (golesValencia*100)/golesTotales;
			porcentajeGolesVardrid = (golesVardrid*100)/golesTotales;
			
//			Creamos los Strings
			String textoGolesValencia = "- Goles marcados por el Valencia ";
			String textoGolesVardrid = "- Goles marcados por el Vardrid ";
			String textoPorcentajeGolesValencia = "- % goles por el Valencia ";
			String textoPorcentajeGolesVardrid = "- % goles por el Vardrid ";
			
			System.out.println("Goles totales marcados: "+golesTotales);
			System.out.println(textoPunto.repeat(100));
			System.out.println("Goles marcados por cada equipo");
			System.out.printf("%-40s %-3s %n%-40s %-3s %n",textoGolesValencia,golesValencia,textoGolesVardrid,golesVardrid);
			System.out.println(textoPunto.repeat(100));
			System.out.println("Porcentajes de gol de cada equipo");
			System.out.printf("%-40s %-5s %-1s%n%-40s %-5s %-1s %n",textoPorcentajeGolesValencia,porcentajeGolesValencia,textoPorcentaje,textoPorcentajeGolesVardrid,porcentajeGolesVardrid,textoPorcentaje);
			
			break;	
			
		case 8:
//			Calculamos partidos totales y % de victorias/empates
			tarjetasRojasTotales = tarjetaRojaValencia + tarjetaRojaVardrid;
			porcentajeRojasValencia = (tarjetaRojaValencia*100)/tarjetasRojasTotales;
			porcentajeRojasVardrid = (tarjetaRojaVardrid*100)/tarjetasRojasTotales;
			
//			Creamos los Strings
			String textoRojasValencia = "- Rojas para el Valencia ";
			String textoRojasVardrid = "- Rojas para el Vardrid ";
			String textoPorcentajeRojasValencia = "- % rojas para el Valencia ";
			String textoPorcentajeRojasVardrid = "- % rojas para el Vardrid ";
			
			System.out.println("Rojas totales señaladas: "+tarjetasRojasTotales);
			System.out.println(textoPunto.repeat(100));
			System.out.println("Rojas señaladas para cada equipo");
			System.out.printf("%-40s %-3s %n%-40s %-3s %n",textoRojasValencia,tarjetaRojaValencia,textoRojasVardrid,tarjetaRojaVardrid);
			System.out.println(textoPunto.repeat(100));
			System.out.println("Porcentajes de rojas señaladas para cada equipo");
			System.out.printf("%-40s %-5s %-1s%n%-40s %-5s %-1s %n",textoPorcentajeRojasValencia,porcentajeRojasValencia,textoPorcentaje,textoPorcentajeRojasVardrid,porcentajeRojasVardrid,textoPorcentaje);
			
			break;	
			
			
		case 9:
			System.out.println("Minutos totales jugados: "+minutosTotales);
			
			break;
			
		case 0:	
			System.out.println("Saliendo del programa");
			controlMenu = 10;
			break;
		default:
			System.out.println("Opción no encontrada");
			break;
		
		
			}
		
		}

	}
}
