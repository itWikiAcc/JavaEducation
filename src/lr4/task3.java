package lr4;

public class task3 {

    public static void main(String[] args) {

        int k = 23;
        int l = 11;

        int[][] arr = new int[k][l];

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                arr[i][j] = 2;
            }
        }

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
}
