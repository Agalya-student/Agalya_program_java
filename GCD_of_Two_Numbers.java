import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = Math.abs(sc.nextInt());
        int b = Math.abs(sc.nextInt());
        int max=0;
         if(a == 0 || b == 0) {
            System.out.println("-1");
            return;
        }
        for(int i=1;i<=a && i<=b;i++)
        {
            if(a%i==0 && b%i==0)
            {
                
                    max=i;
                
            }
            
        }
        if(max!=0)
        {
            
        
        System.out.println(max);}
        else{
            System.out.println("-1");
        }
        
        
    }
}
