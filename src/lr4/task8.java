package lr4;

import java.util.Scanner;

public class task8 {

    public static String shifr(String str, int kluch) {

        char[] mass = str.toCharArray();
        long[] chisla = new long[mass.length];
        char[] narr = new char[mass.length];

        for (int i = 0; i < mass.length; i++) {
            chisla[i] = mass[i] + kluch;
            narr[i] = (char) chisla[i];
        }

        return new String(narr);
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст для шифрования");
        String text = in.nextLine();

        System.out.println("Введите ключ");
        int key = in.nextInt();

        String shifrText = shifr(text, key);
        System.out.println("Текст после преобразования: " + shifrText);

        System.out.println("Выполнить обратное преобразование? (y/n)");
        in.nextLine();
        String otvet = in.nextLine();

        if (otvet.equals("y")) {
            String deshifrText = shifr(shifrText, -key);
            System.out.println("Текст после обратного преобразования: " + deshifrText);
        } else if (otvet.equals("n")) {
            System.out.println("До свидания!");
        } else {
            System.out.println("Введите корректный ответ");
        }
    }
}