package lr2;

import java.util.Scanner;

public class task5 {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число:");
        int chisl = in.nextInt();

        int tish = (chisl / 1000) % 10;

        System.out.println("В числе " + tish + " тысяч");
        in.close();
    }
}
