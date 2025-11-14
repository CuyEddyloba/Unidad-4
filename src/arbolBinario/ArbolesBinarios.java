package arbolBinario;
/**
 * Clase que me permite trabajar con las operaciones de arboles
 * @author eduar
 */
public class ArbolesBinarios {
    
    /**
     * Metodo que me permite agregar un nuevo nodo a la estructura de un arbol
     * @param raiz nodo a evaluar
     * @param nuevo nuevo nodo
     */
    public static void agregarNuevoNodo(Nodo raiz, Nodo nuevo){
        if(raiz.numero < nuevo.numero){
            // Me voy a la Derecha
            if (raiz.hijoDerecho == null){
                raiz.hijoDerecho = nuevo; // Está libre
            } else{
                agregarNuevoNodo(raiz.hijoDerecho, nuevo);
            }
        }else{
            // Me voy a la Izquierda
            if (raiz.hijoIzquierdo == null){
                raiz.hijoIzquierdo = nuevo; // Está libre
            } else{
                agregarNuevoNodo(raiz.hijoIzquierdo, nuevo);
            }
        }
    }
    
    public static void main(String[] args) {
        
    }
}
