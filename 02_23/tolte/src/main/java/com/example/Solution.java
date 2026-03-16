package com.example;

public class Solution {
    public static void task01() {
        int[][] matrix = new int[3][4];

        matrix[0][0] = 15;
        matrix[0][1] = 20;
        matrix[0][2] = 25;
        matrix[0][3] = 30;

        matrix[1][0] = 35;
        matrix[1][1] = 40;
        matrix[1][2] = 45;
        matrix[1][3] = 50;

        matrix[2][0] = 55;
        matrix[2][1] = 60;
        matrix[2][2] = 65;
        matrix[2][3] = 70;

        
        int[][] matrix2 = {
            {15,20,25},
            {30,35,40},
            {45,50,55}
        };
        System.out.println("A mátrix elemei: ");
        for (int i = 0 ; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                
                System.out.println(matrix[i][j]);
            }
        }
            
        System.out.println("A mátrix elemei: ");
        for (int i = 0 ; i < matrix2.length; i++){
            for(int j = 0; j < matrix2[i].length; j++){
                
                System.out.println(matrix2[i][j]);
            }
        }
        

    }
}
