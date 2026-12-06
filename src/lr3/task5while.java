package lr3;

import java.util.Scanner;

public class task5while {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел в сумме: ");
        int chisel = in.nextInt();
        int sum = 0;
        int chislo = 1;
        int i = 0;

        while (i < chisel) {
            if (chislo % 5 == 2 || chislo % 3 == 1) {
                System.out.print(chislo + " ");
                sum = sum + chislo;
                i++;
            }
            chislo++;
        }

        System.out.println();
        System.out.println("Сумма: " + sum);
        in.close();
    }
}