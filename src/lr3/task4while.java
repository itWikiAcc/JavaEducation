package lr3;

import java.util.Scanner;

public class task4while {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите числа: ");
        int x = in.nextInt();
        int y = in.nextInt();
        int min;
        int max;

        if (x > y) {
            min = y;
            max = x;
        }
        else {
            min = x;
            max = y;
        }

        int i = min;
        while (i <= max) {
            System.out.print(i + " ");
            i++;
        }
        in.close();
    }
}