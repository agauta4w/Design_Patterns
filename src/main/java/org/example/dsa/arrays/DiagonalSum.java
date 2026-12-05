package org.example.dsa.arrays;

import java.util.Arrays;

public class DiagonalSum {
    public static void main(String[] args) {


        int[][] nums = {{1, 2, 3}, {5, 6, 2}, {1,2,3}};
        int[][] num2 = {{1, 2}, {5, 6}};
        System.out.println(diagonalSum(nums));
        System.out.println(diagonalSum(num2));

        System.out.println(diagonalSumOptimized(nums));
        System.out.println(diagonalSumOptimized(num2));

    }

    static int diagonalSum(int[][] arr) {
        int sum =0;

        for(int i =0; i < arr.length; i++){
            for(int j =0; j < arr.length; j++){
                if(i == j){
                    sum += arr[i][j];
                }
            }
        }
        return sum;
    }

    static int diagonalSumOptimized(int[][] arr) {

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i][i];
        }

        return sum;
    }
}
