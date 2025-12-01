import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        
        Scanner obj = new Scanner(System.in);
        int n=obj.nextInt();
        int c=0;
        for(int i=1;i<n/2;i++)
        {
            if(n%i==0)
            {
                c++;
            }
            }if(c>1)
            {
                System.out.print("no");
            }
            else{
                System.out.print("yes");
                
            }
        
       
    }
}