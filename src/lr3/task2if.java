package lr3;

import java.util.Scanner;

public class task2if {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("День недели: ");
        String den = in.nextLine();

        if (den.equalsIgnoreCase("понедельник")) {
            System.out.println("1");
        }
        else if (den.equalsIgnoreCase("вторник")) {
            System.out.println("2");
        }
        else if (den.equalsIgnoreCase("среда")) {
            System.out.println("3");
        }
        else if (den.equalsIgnoreCase("четверг")) {
            System.out.println("4");
        }
        else if (den.equalsIgnoreCase("пятница")) {
            System.out.println("5");
        }
        else if (den.equalsIgnoreCase("суббота")) {
            System.out.println("6");
        }
        else if (den.equalsIgnoreCase("воскресенье")) {
            System.out.println("7");
        }
        else {
            System.out.println("Такого дня нет");
        }
        in.close();
    }
}