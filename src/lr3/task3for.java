package lr3;

import java.util.Scanner;

public class task3for {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел: ");
        int chisl = in.nextInt();

        int a = 1, b = 1;
        for (int i = 1; i <= chisl; i++) {
            System.out.print(a + " ");
            int h = a + b;
            a = b;
            b = h;
        }
        in.close();
    }
}