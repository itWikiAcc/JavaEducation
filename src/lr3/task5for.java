package lr3;

import java.util.Scanner;

public class task5for {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел: ");
        int chisel = in.nextInt();
        int sum = 0;
        int chislo = 1;

        for (int i = 0; i < chisel; i++) {
            while (chislo % 5 != 2 && chislo % 3 != 1) {
                chislo++;
            }

            System.out.print(chislo + " ");
            sum = sum + chislo;
            chislo++;
        }

        System.out.println("Сумма: " + sum);
        in.close();
    }
}