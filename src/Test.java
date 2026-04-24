import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Test {

    static ArrayList<String> tpalabros = new ArrayList<String>(
            Arrays.asList("caca", "culo", "pedo", "pis"));

    public static void main(String argv[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce tus mensajes, o pulsa . Para terminar:");

        String linea = "";

        do {
            try {
                linea = leerLineaOK(sc);
                if (!linea.equals(".")) {
                    System.out.println("OK");
                }
            } catch (BurradasNOException e) {
                System.out.println(e.getMessage());
            }
        } while (!linea.equals("."));

        System.out.println("Fin de programa.");
    }

    public static String leerLineaOK(Scanner sc) throws BurradasNOException {

        String linea = sc.nextLine();

        String lineaLower = linea.toLowerCase();

        for (String palabra : tpalabros) {
            if (lineaLower.contains(palabra)) {
                throw new BurradasNOException(palabra);
            }
        }

        return linea;
    }
}