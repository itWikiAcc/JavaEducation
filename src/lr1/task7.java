package lr1;

import java.util.Scanner;

public class task7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите ваш возраст: ");
        int godrojd = in.nextInt();

        int age = 2026 - godrojd;

        System.out.println("Вы родились в " + age + " году");
        in.close();
    }
}