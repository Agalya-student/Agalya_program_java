import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String S = obj.next();

        String rev = "";
        for (int i = S.length() - 1; i >= 0; i--) {
            rev = rev + S.charAt(i);
        }
        if (S.equals(rev)) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}
