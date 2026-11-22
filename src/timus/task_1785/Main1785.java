import java.util.Scanner;
import java.io.PrintWriter;

public class Main1785 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int chisl = in.nextInt();

        if(chisl <= 4){
            System.out.println("few");
        }
        else if(chisl <= 9){
            System.out.println("several");
        }
        else if(chisl <= 19){
            System.out.println("pack");
        }
        else if(chisl <= 49){
            System.out.println("lots");
        }
        else if(chisl <= 99){
            System.out.println("horde");
        }
        else if(chisl <= 249){
            System.out.println("throng");
        }
        else if(chisl <= 499){
            System.out.println("swarm");
        }
        else if(chisl <= 999){
            System.out.println("zounds");
        }
        else{
            System.out.println("legion");
        }
        out.flush();
    }
}