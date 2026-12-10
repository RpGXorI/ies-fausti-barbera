import java.util.Scanner;
	public class EjercicioEspecial1DAMSergioBleda {

		public static void main(String[] args) {
		// TODO Auto-generated method stub
			
			// Viaje segido para llegar a Varsovia en Polonia
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Introduce el día de salida: ");
	        int diaSalida = sc.nextInt();

	        System.out.print("Introduce la hora de salida: ");
	        int horaSalida = sc.nextInt();

	        System.out.print("Introduce los minutos de salida: ");
	        int minSalida = sc.nextInt();

	        System.out.print("Introduce los segundos de salida: ");
	        int segSalida = sc.nextInt();

	        // 2. Cabecera inicial del programa
	        System.out.println("\n");
	        System.out.println("DESCRIPCIÓN DEL VIAJE \n");
	        System.out.println("Viaje desde Alaquàs hasta Varsovia sin parar.");
	        System.out.println("----------------------------------------------------------------------------------");

	        // Distancias individuales
	        int distGirona = 430;
	        int distMontpellier = 250;
	        int distLyon = 300;
	        int distEstrasburgo = 490;
	        int distNuremberg = 410;
	        int distVarsovia = 810;

	        int distanciaTotal = distGirona + distMontpellier + distLyon + distEstrasburgo + distNuremberg + distVarsovia;
	        System.out.println("Distancia Total del viaje: " + distanciaTotal + " km");

	        int salidaEnSegundos = (diaSalida * 86400) + (horaSalida * 3600) + (minSalida * 60) + segSalida;
	        int acumuladoSegundos = 0;

	        System.out.println("----------------------------------------------------------------------------------");
	        System.out.printf("%-25s %-18s %-18s %-20s %n", "PUNTO DE PASO", "TIEMPO PARCIAL", "TIEMPO ACUMULADO", "LLEGADA");
	        System.out.println("----------------------------------------------------------------------------------");

	        // Salida (Alaquàs)
	        String textoSalida = "Día " + diaSalida + " " + horaSalida + ":" + minSalida + ":" + segSalida;
	        System.out.printf("%-25s %-18s %-18s %-20s %n", "Alaquàs (Salida)", "0h 0m", "0h 0m", textoSalida);

	        // TRAMO 1: Girona
	        int segGirona = (int) ((distGirona / 100.0) * 3600);
	        acumuladoSegundos = acumuladoSegundos + segGirona;

	        int horasGirona = segGirona / 3600;
	        int minsGirona = (segGirona % 3600) / 60;

	        int horasAcumGirona = acumuladoSegundos / 3600;
	        int minsAcumGirona = (acumuladoSegundos % 3600) / 60;

	        int totalSegGirona = salidaEnSegundos + acumuladoSegundos;
	        int diaLlegGirona = totalSegGirona / 86400;
	        int horaLlegGirona = (totalSegGirona % 86400) / 3600;

	        String parcGirona = horasGirona + "h " + minsGirona + "m";
	        String acumGirona = horasAcumGirona + "h " + minsAcumGirona + "m";
	        String llegGirona = "Día " + diaLlegGirona + " (" + horaLlegGirona + "h)";

	        System.out.printf("%-25s %-18s %-18s %-20s %n", "Girona (España)", parcGirona, acumGirona, llegGirona);

	        // TRAMO 2: Montpellier
	        int segMontpellier = (int) ((distMontpellier / 110.0) * 3600);
	        acumuladoSegundos = acumuladoSegundos + segMontpellier;

	        int horasMontpellier = segMontpellier / 3600;
	        int minsMontpellier = (segMontpellier % 3600) / 60;

	        int horasAcumMontpellier = acumuladoSegundos / 3600;
	        int minsAcumMontpellier = (acumuladoSegundos % 3600) / 60;

	        int totalSegMontpellier = salidaEnSegundos + acumuladoSegundos;
	        int diaLlegMontpellier = totalSegMontpellier / 86400;
	        int horaLlegMontpellier = (totalSegMontpellier % 86400) / 3600;

	        String parcMontpellier = horasMontpellier + "h " + minsMontpellier + "m";
	        String acumMontpellier = horasAcumMontpellier + "h " + minsAcumMontpellier + "m";
	        String llegMontpellier = "Día " + diaLlegMontpellier + " (" + horaLlegMontpellier + "h)";

	        System.out.printf("%-25s %-18s %-18s %-20s %n", "Montpellier (Francia)", parcMontpellier, acumMontpellier, llegMontpellier);

	        // TRAMO 3 Lyon
	        int segLyon = (int) ((distLyon / 110.0) * 3600);
	        acumuladoSegundos = acumuladoSegundos + segLyon;

	        int horasLyon = segLyon / 3600;
	        int minsLyon = (segLyon % 3600) / 60;

	        int horasAcumLyon = acumuladoSegundos / 3600;
	        int minsAcumLyon = (acumuladoSegundos % 3600) / 60;

	        int totalSegLyon = salidaEnSegundos + acumuladoSegundos;
	        int diaLlegLyon = totalSegLyon / 86400;
	        int horaLlegLyon = (totalSegLyon % 86400) / 3600;

	        String parcLyon = horasLyon + "h " + minsLyon + "m";
	        String acumLyon = horasAcumLyon + "h " + minsAcumLyon + "m";
	        String llegLyon = "Día " + diaLlegLyon + " (" + horaLlegLyon + "h)";

	        System.out.printf("%-25s %-18s %-18s %-20s %n", "Lyon (Francia)", parcLyon, acumLyon, llegLyon);

	        // TRAMO 4 Estrasburgo
	        int segEstrasburgo = (int) ((distEstrasburgo / 110.0) * 3600);
	        acumuladoSegundos = acumuladoSegundos + segEstrasburgo;

	        int horasEstrasburgo = segEstrasburgo / 3600;
	        int minsEstrasburgo = (segEstrasburgo % 3600) / 60;

	        int horasAcumEstrasburgo = acumuladoSegundos / 3600;
	        int minsAcumEstrasburgo = (acumuladoSegundos % 3600) / 60;

	        int totalSegEstrasburgo = salidaEnSegundos + acumuladoSegundos;
	        int diaLlegEstrasburgo = totalSegEstrasburgo / 86400;
	        int horaLlegEstrasburgo = (totalSegEstrasburgo % 86400) / 3600;

	        String parcEstrasburgo = horasEstrasburgo + "h " + minsEstrasburgo + "m";
	        String acumEstrasburgo = horasAcumEstrasburgo + "h " + minsAcumEstrasburgo + "m";
	        String llegEstrasburgo = "Día " + diaLlegEstrasburgo + " (" + horaLlegEstrasburgo + "h)";

	        System.out.printf("%-25s %-18s %-18s %-20s %n", "Estrasburgo (Francia)", parcEstrasburgo, acumEstrasburgo, llegEstrasburgo);

	        // TRAMO 5 Nuremberg
	        int segNuremberg = (int) ((distNuremberg / 120.0) * 3600);
	        acumuladoSegundos = acumuladoSegundos + segNuremberg;

	        int horasNuremberg = segNuremberg / 3600;
	        int minsNuremberg = (segNuremberg % 3600) / 60;

	        int horasAcumNuremberg = acumuladoSegundos / 3600;
	        int minsAcumNuremberg = (acumuladoSegundos % 3600) / 60;

	        int totalSegNuremberg = salidaEnSegundos + acumuladoSegundos;
	        int diaLlegNuremberg = totalSegNuremberg / 86400;
	        int horaLlegNuremberg = (totalSegNuremberg % 86400) / 3600;

	        String parcNuremberg = horasNuremberg + "h " + minsNuremberg + "m";
	        String acumNuremberg = horasAcumNuremberg + "h " + minsAcumNuremberg + "m";
	        String llegNuremberg = "Día " + diaLlegNuremberg + " (" + horaLlegNuremberg + "h)";

	        System.out.printf("%-25s %-18s %-18s %-20s %n", "Nuremberg (Alemania)", parcNuremberg, acumNuremberg, llegNuremberg);

	        // TRAMO 6 Varsovia 
	        int segVarsovia = (int) ((distVarsovia / 110.0) * 3600);
	        acumuladoSegundos = acumuladoSegundos + segVarsovia;

	        int horasVarsovia = segVarsovia / 3600;
	        int minsVarsovia = (segVarsovia % 3600) / 60;

	        int horasAcumVarsovia = acumuladoSegundos / 3600;
	        int minsAcumVarsovia = (acumuladoSegundos % 3600) / 60;

	        int totalSegVarsovia = salidaEnSegundos + acumuladoSegundos;
	        int diaLlegVarsovia = totalSegVarsovia / 86400;
	        int horaLlegVarsovia = (totalSegVarsovia % 86400) / 3600;

	        String parVarsovia = horasVarsovia + "h " + minsVarsovia + "m";
	        String acuVarsovia = horasAcumVarsovia + "h " + minsAcumVarsovia + "m";
	        String llegVarsovia = ("Día ") + diaLlegVarsovia + " (" + horaLlegVarsovia + "h)";

	        System.out.printf("%-25s %-18s %-18s %-20s %n", "Varsovia (Llegada)", parVarsovia, acuVarsovia, llegVarsovia);
	        
	        
	    }
	}