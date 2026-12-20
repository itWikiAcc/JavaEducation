package lr4;

public class task4 {

    public static void main(String[] args) {

        int k = 10;

        int[][] arr = new int[k][k];

        for (int i = 0; i < k; i++) {
            for (int j = 0; j <= i; j++) {
                arr[i][j] = 2;
            }
        }

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
}
