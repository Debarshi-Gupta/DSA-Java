package Udemy.Module5_SearchAndSort;

import java.util.Arrays;

public class Problem7_MatrixStaircaseSearch {

    public static int[] matrixStaircaseSearch (int[][] matrix, int target) {

        int[] result = new int[2];

        int i = 0;
        int j = matrix[0].length-1;

        while (i<matrix.length && j>=0) {
            if (matrix[i][j]==target) {
                result[0] = i;
                result[1] = j;
                return result;
            }
            else if (matrix[i][j]<target) {
                i++;
            }
            else {
                j--;
            }
        }

        Arrays.fill(result, -1);
        return result;
    }

    public static void main (String[] args) {

        int[][] matrix = {
                {1, 4, 9},
                {2, 5, 10},
                {6, 7, 11}
        };

        // [1, 2]
        System.out.println(Arrays.toString(matrixStaircaseSearch(matrix, 10)));

        // [-1, -1]
        System.out.println(Arrays.toString(matrixStaircaseSearch(matrix, 8)));

        // [-1, -1]
        System.out.println(Arrays.toString(matrixStaircaseSearch(matrix, 0)));
    }
}
