package lr3;

import java.util.Scanner;

public class task6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите размер массива: ");
        int razmer = in.nextInt();

        if (razmer <= 0) {
            System.out.println("Размер должен быть больше 0");
        } else {
            int[] nums = new int[razmer];
            int znach = 2;

            for (int i = 0; i < razmer; i++) {
                nums[i] = znach;
                System.out.println(znach + " ");
                znach = znach + 5;
            }
        }
        in.close();
    }
}

