package lr1;

import java.util.Scanner;

public class task9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число: ");
        int chisl = in.nextInt();

        int min = chisl - 1;
        int plus = chisl + 1;
        int kvadr = (min + chisl + plus) * (min + chisl + plus);

        System.out.println("Вывод: " + min + ", " + chisl + ", " + plus + ", " + kvadr);
        in.close();
    }
}