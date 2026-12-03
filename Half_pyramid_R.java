import java.util.*;
import java.util.Scanner;

public class Half_pyramid_R {
    public static void main(String[] args) {
        
        Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter the Number of Rows: ");
        int n = sc.nextInt();
        
        for( int i = n; i > 0; i -- ) {
            for( int j = 1; j < i; j ++) {
                System.out.print("  "+ j);
            }
            System.out.println();
        }
    }                           
}
