import java.util.Scanner;

public class Star_ptr_R {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows:");
        // Corrected the Scanner instantiation and method name                          
        int n = sc.nextInt();

        for (int i = n; i > 0; i--) {
            for (int j = 0; j < i ; j++) {
                System.out.print(" * ");
            }
            System.out.println(" ");
        }
    }
};