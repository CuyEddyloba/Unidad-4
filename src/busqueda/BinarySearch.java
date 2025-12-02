package busqueda;

import java.util.Arrays;

/**
 *
 * @author eduar
 */
public class BinarySearch {
    public static void main(String[] args) {
        int[] numeros = {5,2,9,1,6};
        
        Arrays.sort(numeros);
        int index = Arrays.binarySearch(numeros,6);
        
        if (index >= 0){
            System.out.println("Encontrado en el indice: " + index);
        } else {
            System.out.println("No encontrado");
        }
    }
}
