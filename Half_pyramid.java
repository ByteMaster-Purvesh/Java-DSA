import java.util.*;
import java.util.Scanner;

public class Half_pyramid {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows:");
        int n = sc.nextInt();

        for( int i = 0; i < n; i++ ) {
            for( int j = 1; j <= i ; j++) {
                System.out.print(j);
            }
            System.out.println("");
        }
    }
}