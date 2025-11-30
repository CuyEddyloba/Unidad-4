package ordenamientos;
import java.util.Arrays;
import java.util.Scanner;
/**
 * Ejemplo del ejercicio o algoritmo de QuickSort con nombres
 * @author eduar
 */
public class QuickSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[5];

        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Ingresa el nombre " + (i+1) + ": ");
            nombres[i] = sc.nextLine();
        }
        
        quicksort(nombres, 0, nombres.length - 1);
        System.out.println("Ordenado: " + Arrays.toString(nombres));
    }

    public static void quicksort(String[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int uFPivote = acomodaPivote(arr, inicio, fin);
            quicksort(arr, inicio, uFPivote - 1);
            quicksort(arr, uFPivote + 1, fin);
        }
    }

    public static int acomodaPivote(String[] arr, int inicial, int fin) {
        String pivote = arr[fin];
        int posIntercambio = inicial - 1;

        for (int i = inicial; i < fin; i++) {
            if (arr[i].compareTo(pivote) <= 0) {
                posIntercambio++;
                String aux = arr[posIntercambio];
                arr[posIntercambio] = arr[i];
                arr[i] = aux;
            }
        }

        // Intercambiar el pivote a su posición correcta
        String aux = arr[posIntercambio + 1];
        arr[posIntercambio + 1] = arr[fin];
        arr[fin] = aux;

        return posIntercambio + 1;
    }
}