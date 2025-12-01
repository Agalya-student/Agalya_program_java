import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int size = s.length();

        char[] arr = new char[size];
        char[] odd = new char[size];
        char[] even = new char[size];

        // Store characters into array
        for(int i = 0; i < size; i++) {
            arr[i] = s.charAt(i);
        }

        int o = 0, e = 0;   // indexes for odd and even arrays

        // separate characters based on positions
        for(int i = 0; i < size; i++) {
            if((i + 1) % 2 != 0) {
                odd[o++] = arr[i];
            } else {
                even[e++] = arr[i];
            }
        }

        // print result
        for(int i = 0; i < o; i++) {
            System.out.print(odd[i]);
        }

        System.out.print(" ");

        for(int i = 0; i < e; i++) {
            System.out.print(even[i]);
        }
    }
}
