package busqueda;

import java.util.ArrayList;

/**
 * Metodo de busqueda con IndexOf
 * @author eduar
 */
public class IndexOf {
    public static void main(String[] args) {
        ArrayList <String> frutas = new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Naranja");
        frutas.add("Banana");
        
        int indice = frutas.indexOf("Naranja");
        
        if (indice != -1){
            System.out.println("Banana esta en el indice: " + indice);
        } else {
            System.out.println("No encontrado");
        }
    }
}
