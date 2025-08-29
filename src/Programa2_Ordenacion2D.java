/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author NATHALIA BARREIRO
 */

//Programa 2: Ordenación de Arreglo Multidimensional

import java.util.Arrays;
public class Programa2_Ordenacion2D {
     public static void ordenarFila(int[][] matriz, int fila) {
        if (fila >= 0 && fila < matriz.length) {
            Arrays.sort(matriz[fila]); 
        } else {
            System.out.println("Número de fila inválido.");
        }
    }
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
    /**
     * @param args the command line arguments
     */   
    public static void main(String[] args) {
        int[][] matriz = {
            {34, 12, 25},
            {9, 78, 56},
            {44, 3, 67}
        };
        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        int filaOrdenar = 1; 
        ordenarFila(matriz, filaOrdenar);

        System.out.println("\nMatriz con la fila " + filaOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }
    
}
    

