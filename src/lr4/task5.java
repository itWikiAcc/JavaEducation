package lr4;

import java.util.Random;

public class task5 {

    public static void main(String[] args) {

        int k = 3;
        int l = 5;

        int[][] arr = new int[k][l];
        Random rnd = new Random();

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                arr[i][j] = rnd.nextInt(200);
            }
        }

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println();

        int[][] perenos = new int[l][k];

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                perenos[j][i] = arr[i][j];
            }
        }

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < k; j++) {
                System.out.print(perenos[i][j] + " ");
            }
            System.out.println();
        }
    }
}