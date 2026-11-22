package lr2;

import java.util.Scanner;

public class task1 {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число:");
        int chisl = in.nextInt();

        if(chisl % 3 == 0){
            System.out.println("Число делится на три");
        }
        else{
            System.out.println("Число не делится на три");
        }
        in.close();
    }
}
