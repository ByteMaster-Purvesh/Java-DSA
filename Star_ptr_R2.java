import java.util.Scanner;

public class Star_ptr_R2 {
    public static void main(String[] args) {
        
        Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter the Number of Rows: ");
        int n = sc.nextInt();

        for( int i = 0; i < n; i ++ ) {
            for( int j = 0; j < n; j ++) {
                if( j < i ){
                    System.out.print("  ");
                } else{
                    System.out.print("  * ");
                }
            }
            System.out.println();
        }
        
        for( int i = n; i > 0; i -- ) {
            for( int j = 1; j <= n; j ++) {
                if( j < i ){
                    System.out.print("  ");
                } else{
                    System.out.print("  * ");
                }
            }
            System.out.println();
        }
    }  
}
