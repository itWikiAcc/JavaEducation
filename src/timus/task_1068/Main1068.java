import java.util.Scanner;

public class Main1068 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int k = 0;

        if (n > 0) {
            for (int i = 1; i <= n; i++) {
                k = k + i;
            }
        } else {
            for (int i = n; i <= 1; i++) {
                k = k + i;
            }
        }

        System.out.println(k);
    }
}