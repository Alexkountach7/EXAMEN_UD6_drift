package drift_spain_series;

import java.util.ArrayList;
import java.util.Scanner;

public class DriftSpainSeriesApp {
    public static ArrayList<Inscripcion> pilotosinscritos = new ArrayList<>();
    static void main() {
        Scanner sc = new Scanner(System.in);

        Piloto piloto1 = new Piloto("alex","españa", "skoda",EstadoCoche.PENDIENTE);
        Piloto piloto2 = new Piloto("Pedro","españa", "skoda",EstadoCoche.PENDIENTE);
        Piloto piloto3 = new Piloto("Pedro","españa","skoda",EstadoCoche.PENDIENTE);
        Juez juez1 = new Juez("lucas", "alemania");
        Mecanico mecanico1 = new Mecanico("fernando", "España");
        System.out.println("==== BIENVENIDO A LA APP DEL DRIFT SPAIN SERIES DE VALENCIA ====");
        System.out.println("Inscribiendo participantes....");
        System.out.println("nombre: ");
        String nombre = sc.nextLine();
        System.out.print("pais");
        String pais = sc.nextLine();

        piloto1.inscribirse();
        piloto2.inscribirse();
        piloto3.inscribirse();

        piloto1.pagarInscripcion();
        piloto2.pagarInscripcion();





    }
    public static void pilotosInscritos(ArrayList<Inscripcion> listainscritos){

    }

    public static void verGanador(CategoriaDrift categoria){

    }
}
