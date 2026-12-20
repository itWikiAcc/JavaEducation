package lr4;

public class task7 {

    public static void main(String[] args) {

        int k = 7;
        int l = 9;

        int[][] arr = new int[k][l];
        int pepe = 1;

        for (int i = 0; i < k; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < l; j++) {
                    arr[i][j] = pepe++;
                }
            } else {
                for (int j = l - 1; j >= 0; j--) {
                    arr[i][j] = pepe++;
                }
            }
        }

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }
}