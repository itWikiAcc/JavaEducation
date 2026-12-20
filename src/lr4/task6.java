package lr4;

import java.util.Random;

public class task6 {

    public static void main(String[] args) {

        int k = 5;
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

        int dk = rnd.nextInt(k);
        int dl = rnd.nextInt(l);
        System.out.print(dk);
        System.out.print(dl);

        int[][] novi = new int[k - 1][l - 1];

        int ni = 0;
        int nj = 0;

        for (int i = 0; i < k; i++) {
            if (i == dk) continue;
            nj = 0;
            for (int j = 0; j < l; j++) {
                if (j == dl) continue;
                novi[ni][nj] = arr[i][j];
                nj++;
            }
            ni++;
        }

        System.out.println();

        for (int i = 0; i < k - 1; i++) {
            for (int j = 0; j < l - 1; j++) {
                System.out.print(novi[i][j] + " ");
            }
            System.out.println();
        }
    }
}