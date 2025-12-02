package busqueda;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase con Streams
 * @author eduar
 */
public class Streams {
    public static void main(String[] args) {
        List <String> nombres = Arrays.asList("Ana", "Luis", "Alberto", "Bea");
        
        List <String> resultado = nombres.stream().filter(n -> n.startsWith("A")).collect(Collectors.toList());
        
        System.out.println(resultado);
    }
}
