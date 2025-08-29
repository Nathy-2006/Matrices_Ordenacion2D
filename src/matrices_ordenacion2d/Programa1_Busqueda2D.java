/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matrices_ordenacion2d;

/**
 *
 * @author NATHALIA BARREIRO
 */

//Programa 1: Búsqueda en Arreglo Multidimensional

public class Programa1_Busqueda2D{public static int[] buscarValor(int[][] matriz, int valor) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valor) {
                    return new int[]{i, j}; 
                }
            }
        }
        return new int[]{-1, -1}; // no encontrado
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)  {
        int [][] matriz = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };
        
        int valorBuscado = 50;
        int[] posicion = buscarValor(matriz, valorBuscado);

        if (posicion[0] != -1) {
            System.out.println("Valor " + valorBuscado + " encontrado en posición ["
                    + posicion[0] + ", " + posicion[1] + "]");
        } else {
            System.out.println("Valor " + valorBuscado + " no encontrado en la matriz.");
        }
       
    }
    
}
