import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s = sc.next();   
        
        long product = 1;
        
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';  
            product *= digit;
        }
        
        System.out.println(product);
    }
}
