import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);
        String s = obj.next();

        String v = "aeiouAEIOU";
        boolean flag = false;   

        for (int i = 0; i < s.length(); i++) {
            if (v.indexOf(s.charAt(i)) != -1) {  
                flag = true;    
                break;          
            }
        }

        if (flag) {
            System.out.println("yes");  
        } else {
            System.out.println("no");    
        }

    }
}
