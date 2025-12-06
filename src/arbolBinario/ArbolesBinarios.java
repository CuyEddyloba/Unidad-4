package arbolBinario;

import java.util.Scanner;

/**
 * Clase que me permite trabajar con las operaciones de arboles
 * @author eduar
 */
public class ArbolesBinarios {
    
    public static void AgregarNuevoNodo(Nodo raiz, Nodo nuevo) {
        if (raiz.valor.compareTo(nuevo.valor) < 0) {
            if (raiz.hijoDerecho == null) {
                raiz.hijoDerecho = nuevo;
            } else {
                AgregarNuevoNodo(raiz.hijoDerecho, nuevo);
            }
        } else {
            if (raiz.hijoIzquierdo == null) {
                raiz.hijoIzquierdo = nuevo;
            } else {
                AgregarNuevoNodo(raiz.hijoIzquierdo, nuevo);
            }
        }
    }

    // ---------------- RECORRIDOS ----------------
    public static void preorden(Nodo inicia){
        if (inicia != null){
            System.out.println("Valor: " + inicia.valor);
            preorden(inicia.hijoIzquierdo);
            preorden(inicia.hijoDerecho);
        }
    }

    public static void inorden(Nodo inicia){
        if (inicia != null){
            inorden(inicia.hijoIzquierdo);
            System.out.println("Valor: " + inicia.valor);
            inorden(inicia.hijoDerecho);
        }
    }

    public static void postorden(Nodo inicia){
        if (inicia != null){
            postorden(inicia.hijoIzquierdo);
            postorden(inicia.hijoDerecho);
            System.out.println("Valor: " + inicia.valor);
        }
    }

    // ---------------- BÚSQUEDA ----------------
    // Retorna el número de pasos hasta encontrar el valor en Preorden
    public static int buscarPreorden(Nodo inicia, String valor, int pasos){
        if (inicia != null){
            pasos++;
            if (inicia.valor.equals(valor)) return pasos;
            int izq = buscarPreorden(inicia.hijoIzquierdo, valor, pasos);
            if (izq != -1) return izq;
            int der = buscarPreorden(inicia.hijoDerecho, valor, pasos);
            if (der != -1) return der;
        }
        return -1;
    }

    // Retorna el número de pasos hasta encontrar el valor en Inorden                   
    public static int buscarInorden(Nodo inicia, String valor, int pasos){
        if (inicia != null){
            int izq = buscarInorden(inicia.hijoIzquierdo, valor, pasos);
            if (izq != -1) return izq;
            pasos++;
            if (inicia.valor.equals(valor)) return pasos;
            int der = buscarInorden(inicia.hijoDerecho, valor, pasos);
            if (der != -1) return der;
        }
        return -1;
    }

    // Retorna el número de pasos hasta encontrar el valor en Postorden
    public static int buscarPostorden(Nodo inicia, String valor, int pasos){
        if (inicia != null){
            int izq = buscarPostorden(inicia.hijoIzquierdo, valor, pasos);
            if (izq != -1) return izq;
            int der = buscarPostorden(inicia.hijoDerecho, valor, pasos);
            if (der != -1) return der;
            pasos++;
            if (inicia.valor.equals(valor)) return pasos;
        }
        return -1;
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op = 0;
        System.out.println("Programa de Arbol");
        Nodo raiz = null;

        while(op!=6){
            System.out.println("1) Agregar");
            System.out.println("2) Preorden");
            System.out.println("3) Inorden");
            System.out.println("4) Postorden");
            System.out.println("5) Buscar elemento");
            System.out.println("6) Salir");
            op = Integer.parseInt(sc.nextLine());
            switch (op){
                case 1:
                    System.out.println("Dame un valor (número, letra o nombre):");
                    String valor = sc.nextLine();
                    Nodo nuevo = new Nodo();
                    nuevo.valor = valor;
                    if (raiz == null)
                        raiz = nuevo;
                    else
                        AgregarNuevoNodo(raiz, nuevo);
                    break;
                case 2:
                    System.out.println("Preorden");
                    preorden(raiz);
                    break;
                case 3:
                    System.out.println("Inorden");
                    inorden(raiz);
                    break;
                case 4:
                    System.out.println("Postorden");
                    postorden(raiz);
                    break;
                case 5:
                    System.out.println("Ingresa el valor a buscar: ");
                    String buscar = sc.nextLine();
                    int pasosPre = buscarPreorden(raiz, buscar, 0);
                    int pasosIn = buscarInorden(raiz, buscar, 0);
                    int pasosPost = buscarPostorden(raiz, buscar, 0);

                    if (pasosPre == -1 && pasosIn == -1 && pasosPost == -1) {
                        System.out.println("El elemento no está we :( ");
                    } else {
                        System.out.println("Preorden lo encontró en " + pasosPre + " pasos.");
                        System.out.println("Inorden lo encontró en " + pasosIn + " pasos.");
                        System.out.println("Postorden lo encontró en " + pasosPost + " pasos.");
                        
                        int min = Math.min(Math.min(
                            pasosPre == -1 ? Integer.MAX_VALUE : pasosPre,
                            pasosIn == -1 ? Integer.MAX_VALUE : pasosIn),
                            pasosPost == -1 ? Integer.MAX_VALUE : pasosPost);

                        if (min == pasosPre) System.out.println("El método más rápido fue Preorden.");
                        else if (min == pasosIn) System.out.println("El método más rápido fue Inorden.");
                        else if (min == pasosPost) System.out.println("El método más rápido fue Postorden.");
                    }
                    break;
            }
        }
    }
}
