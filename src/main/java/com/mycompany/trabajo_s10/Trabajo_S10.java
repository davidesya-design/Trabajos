/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajo_s10;

/**
 *
 * @author tralk
 */
public class Trabajo_S10 {

    public static void main(String[] args) {
        //Creamos una matriz con notas de 2 alumnos y 3 materias
        //aunque haciendo pruevas se pueden agregar mas 
        int[][] notas = {
            {7, 9, 10},   // Alumno 1
            {10, 10, 9}   // Alumno 2
        };

        //Recorremos la nota  cada alumno
        for (int i = 0; i < notas.length; i++) {
            //aqui se ve que numero de Alumno es 
            System.out.print("Alumno " + (i + 1) + " -> Notas: ");
            int suma = 0;

            //Recorremos cada nota del alumno
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print(notas[i][j] + " "); // Mostrar notas
                suma += notas[i][j];                 // Acumular para el promedio
            }

            //Se calcula el promedio aqui dividiendo las notas sumadas
            //ademas con Double las pase a decimales claramente para convier el resultado a decimal
            double promedio = (double) suma / notas[i].length;
            //%.2f%n   % valor formateado, .2 dos decimales, f número decimal, %n salto de línea.
            System.out.printf("| Prom: %.2f%n", promedio);
        }
    }
}