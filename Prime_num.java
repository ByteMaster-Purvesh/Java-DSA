import java.util.*;
import java.util.Scanner.*;

public class Prime_num {

    public int EventOdd(int num) {
        int i = 2;
        if (num % i == 0) {
            System.out.println("The number " + num + ": " + "Not Prime Number.");

        } else {
            System.out.println("The number " + num + ": " + "Prime Number.");
        }
        return num;
    }

    public static void main(String[] srgs) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check weather the number is ptime or Not : ");
        int num = sc.nextInt();

        Prime_num pm = new Prime_num();
        pm.EventOdd(num);
    }
}
