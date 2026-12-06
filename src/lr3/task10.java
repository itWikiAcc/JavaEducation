package lr3;

import java.util.Random;
import java.util.Scanner;

public class task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите размер массива: ");
        int razmer = in.nextInt();

        int[] nums = new int[razmer];
        Random random = new Random();

        for (int i = 0; i < razmer; i++) {
            nums[i] = random.nextInt(200);
            System.out.print(nums[i] + " ");
        }

        for (int i = 0; i < razmer - 1; i++) {
            for (int j = 0; j < razmer - 1 - i; j++) {
                if (nums[j] < nums[j + 1]) {
                    int h = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = h;
                }
            }
        }

        System.out.println();
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        in.close();
    }
}