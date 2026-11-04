package lr1;

import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите день недели: ");
        String week = in.nextLine();

        System.out.println("Введите месяц: ");
        String month = in.nextLine();

        System.out.println("Введите день месяцв: ");
        int day = in.nextInt();

        System.out.println("Сегодня " + week + " " + day + " " + month);
        in.close();
    }
}