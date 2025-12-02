package busqueda;
import java.util.ArrayList;
/**
 * Clase con el metodo de busqueda Contains
 * @author eduar
 */
public class Contains {
    public static void main(String[] args) {
        ArrayList <Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        
        boolean existe = numeros.contains(20);
        
        if (existe){
            System.out.println("La lista contiene el numero 20");
        }
    }
}
