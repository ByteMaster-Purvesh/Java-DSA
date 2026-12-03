import java.util.Scanner;

public class Star_ptr_R1 {
    public static void main(String[] args) {
        
        Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter the Number of Rows: ");
        int n = sc.nextInt();
        
        for( int i = n; i > 0; i -- ) {
            for( int j = 1; j < n; j ++) {
                if( j < i ){
                    System.out.print("   ");
                } else{
                    System.out.print(" * ");
                }
            }
            System.out.println();
        }
    }  
}
