public class BasicMaths {


    public static boolean isPallendrom( int n) {
        int rnum = reversNumber(n);
        boolean result = false;
        if ( n == rnum) {
            result = true;
        }
        return result;
    }


    public static int reversNumber( int n ) {
        int amount = 0;
        
        while (n != 0) {
            int digit = n % 10;
            amount = amount * 10 + digit;
            n /= 10;
        }
        
        return amount;
    }



    public static int getCountOfNumber(int n) {
        int count = 0;

        while( n != 0) {
            int digit = n % 10;
            count++;
            n = n / 10;
        }
        return count;
    }


    public static int getSumOfDigits(int n) {
        int sum = 0;
        while ( n  != 0 ) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }

        return sum;
    }


    /*  Geting all digits of a number */

    public static void getAllDigits(int n) {
        while (n != 0) {
            int digit = n % 10;
            System.out.println(digit);
            n = n / 10;
        }
    }





    public static int add(int a, int b) {
        return a + b;
    }


    public static int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

    // getAllDigits(12345);
    
    //    System.out.println(isPallendrom(31233213));
    //    System.out.println(getSumOfDigits(45286));
    //    System.out.println(getCountOfNumber(12345678));
    //    System.out.println(add(6, 5)); 
    //    System.out.println(subtract(6, 5));
    }
}
