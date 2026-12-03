import java.util.Scanner;
import java.util.*;

public class All_Prime_btn_n {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 2; j < i; j++) {
                if (n % j == 0) {
                    System.out.println(j + " not prime.");
                } else {
                    System.out.println(j + " Prime numbe. ");
                }                
            }
        }
    }
}
