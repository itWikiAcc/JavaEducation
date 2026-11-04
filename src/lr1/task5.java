package lr1;

import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите год рождения: ");
        int godrojd = in.nextInt();

        int age = 2026 - godrojd;

        System.out.println("Возраст: " + age);
        in.close();
    }
}