package com.darvinsystems.estructuranolineales2.funciones;

import java.util.InputMismatchException;
import java.util.Scanner;

// Clase que representa un nodo del árbol
class Nodo {
    int valor;
    Nodo izquierdo, derecho;

    public Nodo(int valor) {
        this.valor = valor;
        izquierdo = derecho = null;
    }
}

// Clase que representa el Árbol Binario de Búsqueda
class ArbolBinario {
    Nodo raiz;

    // Insertar un valor en el árbol
    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }
        if (valor < actual.valor) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.valor) {
            actual.derecho = insertarRecursivo(actual.derecho, valor);
        }
        // Si el valor ya existe, no se inserta (evita duplicados)
        return actual;
    }

    // Buscar un valor en el árbol
    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return false;
        }
        if (valor == actual.valor) {
            return true;
        }
        return valor < actual.valor
                ? buscarRecursivo(actual.izquierdo, valor)
                : buscarRecursivo(actual.derecho, valor);
    }

    // Recorrido en orden (izquierda, raíz, derecha)
    public void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            inOrden(nodo.derecho);
        }
    }

    // Recorrido preorden (raíz, izquierda, derecha)
    public void preOrden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preOrden(nodo.izquierdo);
            preOrden(nodo.derecho);
        }
    }

    // Recorrido postorden (izquierda, derecha, raíz)
    public void postOrden(Nodo nodo) {
        if (nodo != null) {
            postOrden(nodo.izquierdo);
            postOrden(nodo.derecho);
            System.out.print(nodo.valor + " ");
        }
    }
}

public class Arboles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolBinario arbol = new ArbolBinario();

        try {
            // Insertar valores en el árbol
            System.out.println("Ingrese números para insertar en el árbol (0 para terminar):");
            while (true) {
                int num = sc.nextInt();
                if (num == 0) break;
                arbol.insertar(num);
            }

            // Mostrar recorridos
            System.out.print("Recorrido InOrden: ");
            arbol.inOrden(arbol.raiz);
            System.out.println();

            System.out.print("Recorrido PreOrden: ");
            arbol.preOrden(arbol.raiz);
            System.out.println();

            System.out.print("Recorrido PostOrden: ");
            arbol.postOrden(arbol.raiz);
            System.out.println();

            // Buscar un valor
            System.out.print("Ingrese un número para buscar: ");
            int buscar = sc.nextInt();
            if (arbol.buscar(buscar)) {
                System.out.println("El número " + buscar + " SÍ está en el árbol.");
            } else {
                System.out.println("El número " + buscar + " NO está en el árbol.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar solo números enteros.");
        } finally {
            sc.close();
        }
    }
}
