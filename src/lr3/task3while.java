package lr3;

import java.util.Scanner;

public class task3while {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел: ");
        int chisl = in.nextInt();

        int a = 1, b = 1, i = 1;

        while (i <= chisl) {
            System.out.print(a + " ");
            int h = a + b;
            a = b;
            b = h;
            i++;
        }
        in.close();
    }
}