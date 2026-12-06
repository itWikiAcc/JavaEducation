import java.util.Scanner;

public class Main1409 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int gari = in.nextInt();
        int lari = in.nextInt();

        int prop = gari;
        gari = lari - 1;
        lari = prop - 1;

        System.out.println(gari);
        System.out.println(lari);
        System.out.flush();
    }
}
