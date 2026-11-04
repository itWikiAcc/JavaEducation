package lr1;

import java.util.Scanner;

public class task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите первое число: ");
        int x = in.nextInt();

        System.out.println("Введите второе число: ");
        int y = in.nextInt();

        int sum = x + y;
        int raz = x - y;

        System.out.println("Сумма чисел: " + sum);
        System.out.println("Разность чисел: " + raz);
        in.close();
    }
}