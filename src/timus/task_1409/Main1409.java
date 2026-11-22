import java.util.Scanner;
import java.io.PrintWriter;

public class Main1409 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int gari = in.nextInt();
        int lari = in.nextInt();

        int prop = gari;
        gari = lari - 1;
        lari = prop - 1;

        out.println(gari);
        out.println(lari);
        out.flush();
    }
}
