package lr2;

import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число:");
        int chisl = in.nextInt();

        if(chisl % 5 == 2 && chisl % 7 == 1){
            System.out.println("Число подходит под критерии");
        }
        else{
            System.out.println("Число не подходит под критерии");
        }
        in.close();
    }
}
