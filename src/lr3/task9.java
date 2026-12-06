package lr3;

import java.util.Random;
import java.util.Scanner;

public class task9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите размер массива: ");
        int razmer = in.nextInt();

        int[] nums = new int[razmer];
        Random random = new Random();

        for (int i = 0; i < razmer; i++) {
            nums[i] = random.nextInt(200);
            System.out.println(nums[i]);
        }

        int min = 9999;
        for (int i = 1; i < razmer; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }

        System.out.println("Минимальное значение: " + min);
        System.out.print("Индексы минимальных элементов: ");

        for (int i = 0; i < razmer; i++) {
            if (nums[i] == min) {
                System.out.print(i + " ");
            }
        }
        in.close();
    }
}