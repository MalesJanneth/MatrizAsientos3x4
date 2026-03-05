/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matrizasientos;

/**
 *
 * @author TALIA MALES
 */
import java.util.Scanner;
public class MatrizAsientos {

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int[][] matrizasientos= new int [3][4];
        System.out.print("Ingrese fila (0 a 2): ");
        int fila=sc.nextInt();
        System.out.print("Ingrese columna (0 a 3): ");
        int columna=sc.nextInt();
        matrizasientos [fila][columna]=1;
        System.out.println("Estado de la sala: ");
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
            System.out.print(matrizasientos[i][j]+"");
        }
            System.out.println();
        }
    }
}
