import java.util.*;
import java.util.Scanner.*;

public class Binomial_coefficient {
    public int factorial(int n) {
        int a = 1;
        for (int i = 1; i <= n; i++) {
            a = a * i;
        }
        return a;
    }

    public int bionomial_coefficient(int n, int r){





//               Bionomial_Coefficient  =   nCr





        int numerator = factorial(n);
        int denominator = factorial(r) * factorial(n - r);
        return numerator / denominator;
    }
    public static void main(String[] ares) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n and r to find the bionomial coefficient c(n,r);"
                + " n should be greater than or equal to r : ");
        int n = sc.nextInt();
        int r = sc.nextInt();

        Binomial_coefficient bc = new Binomial_coefficient();
        
        System.out.println("factorial of n : " + bc.factorial(n));
        System.out.println("factorial of r : " + bc.factorial(r));
        System.out.println("factorial of r : " + bc.factorial(n-r));

        System.out.println("Binomial Coefficient : " + bc.bionomial_coefficient(n,r));
    }
}
