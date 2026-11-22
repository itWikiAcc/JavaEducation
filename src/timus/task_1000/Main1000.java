import java.io.PrintWriter;
import java.util.Scanner;

public class Main1000 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int a = in.nextInt();
        int b = in.nextInt();

        int res = a + b;

        out.println(res);
        out.flush();
    }
}