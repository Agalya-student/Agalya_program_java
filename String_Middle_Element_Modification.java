import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int n = s.length();
        char[] arr = s.toCharArray();

        if (n % 2 == 1) {
            
            int mid = n / 2;
            arr[mid] = '*';
        } else {
            
            int mid1 = n / 2 - 1;
            int mid2 = n / 2;
            arr[mid1] = '*';
            arr[mid2] = '*';
        }

        System.out.println(String.valueOf(arr));
    }
}