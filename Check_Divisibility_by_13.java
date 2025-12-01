import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        
        Scanner obj = new Scanner(System.in);
        int s = obj.nextInt();
        if(s%13==0)
        {
            System.out.print("yes");
        }
        else{
            System.out.print("no");
        }
        
        
        
        
    }
}