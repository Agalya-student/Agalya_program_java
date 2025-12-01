import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();

        int product = N * M;

        if(Math.sqrt(product) == (int)Math.sqrt(product)) {
            System.out.print("yes");
        } else {
            System.out.print("no");
        }
    }
}
