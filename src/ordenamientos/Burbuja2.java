package ordenamientos;
import java.util.Arrays;
import java.util.Scanner;
/**
 * En este programa se hace la implementacion del Metodo de ordenamiento de Burbuja 
 * @author eduar
 */
public class Burbuja2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[5];
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Ingresa el nombre " + (i+1) + ": ");
            nombres[i] = sc.nextLine();
        }

        int vueltas = 1;
        for (int j = 0; j < nombres.length - 1; j++) {
            for (int i = 0; i < nombres.length - (j + 1); i++) {
                if (nombres[i].compareTo(nombres[i+1]) > 0) {
                    String aux = nombres[i];
                    nombres[i] = nombres[i+1];
                    nombres[i+1] = aux;
                }
                System.out.println(vueltas + ": " + Arrays.toString(nombres));
                vueltas++;
            }
        }
    }
}
