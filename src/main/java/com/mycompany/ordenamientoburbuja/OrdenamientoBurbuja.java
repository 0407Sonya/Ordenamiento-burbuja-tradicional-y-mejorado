/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ordenamientoburbuja;



import java.util.Arrays;

/**
 * Practica: Ordenamiento Burbuja tradicional y mejorado.
 * @author Sonia Garcia Hernandez
 */
public class  OrdenamientoBurbuja {

    public static void ordenamientoBurbuja(int[] arreglo) {
        if (arreglo == null || arreglo.length <= 1) {
            return;
        }
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }

    public static void ordenamientoBurbujaMejorado(int[] arreglo) {
        if (arreglo == null || arreglo.length <= 1) {
            return;
        }
        int n = arreglo.length;
        boolean intercambio;
        for (int i = 0; i < n - 1; i++) {
            intercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    intercambio = true;
                }
            }
            if (!intercambio) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        // 1. Arreglo desordenado
        int[] desordenadoTrad = {64, 25, 12, 22, 11};
        int[] desordenadoMej = Arrays.copyOf(desordenadoTrad, desordenadoTrad.length);

        System.out.println("=== PRUEBA 1: ARREGLO DESORDENADO ===");
        System.out.println("Estado inicial (tradicional): " + Arrays.toString(desordenadoTrad));
        ordenamientoBurbuja(desordenadoTrad);
        System.out.println("Resultado final (tradicional): " + Arrays.toString(desordenadoTrad));

        System.out.println("Estado inicial (mejorado):    " + Arrays.toString(desordenadoMej));
        ordenamientoBurbujaMejorado(desordenadoMej);
        System.out.println("Resultado final (mejorado):    " + Arrays.toString(desordenadoMej));

        // 2. Arreglo parcialmente ordenado
        int[] parcialTrad = {1, 2, 3, 8, 5, 6};
        int[] parcialMej = Arrays.copyOf(parcialTrad, parcialTrad.length);

        System.out.println("\n=== PRUEBA 2: ARREGLO PARCIALMENTE ORDENADO ===");
        System.out.println("Estado inicial (tradicional): " + Arrays.toString(parcialTrad));
        ordenamientoBurbuja(parcialTrad);
        System.out.println("Resultado final (tradicional): " + Arrays.toString(parcialTrad));

        System.out.println("Estado inicial (mejorado):    " + Arrays.toString(parcialMej));
        ordenamientoBurbujaMejorado(parcialMej);
        System.out.println("Resultado final (mejorado):    " + Arrays.toString(parcialMej));
    }
}
