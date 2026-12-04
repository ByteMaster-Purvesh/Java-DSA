public class BasicMaths {
    public static boolean isPerfectNumber( int n ) {
        boolean perfectNum = false;
        int sum = 0;
        int oldNum = n;

        for (int i = 1; i < n; i++) {
            // System.out.println(" Count - " + i);

            if( n % i == 0 ) {
                // int digit = n/i;
                sum += i;     
                System.out.println(" Factor - " +i);
            }
        }

        if( sum == oldNum ) {
            perfectNum = true;
        }

        System.out.println();
        System.out.println(" \n"+sum);
        System.out.println(oldNum);
        return perfectNum;
    }

    public static void getAllPerfectNum ( int n ) {
        for (int i = 0; i < n; i++) {
            if(isPerfectNumber(i)) {
                System.out.println(i);
            }
        }
    }

    public static boolean isAmstrongNum (int n ) {
        boolean amstrong = false;
        int sum = 0;
        int oldNum = n;

        while( 0 != n ) {
            int digit = n%10;
            sum += digit*digit*digit;
            n /= 10; 
        }
        if( oldNum == sum ) {
            amstrong = true;
        }
        return amstrong;
    }

    public static int getFactiorialOfNumber ( int n ) {
        int factorial = 1;
        if(  0 < n) {
            for (int i = 1; i <= n; i++) {;
                factorial *= i;
            }
        }
        return factorial;
    }


    public static int getLCMNumber ( int a, int b ) {
        int GCD = findGCDNumber(a, b);
        int prod = a*b;
        int LCM = prod/GCD;
        return LCM;
    }

    public static int findGCDNumber ( int a, int b ) {
        while ( b != 0 ) {
            int temp = b;
            b = a % b ;
            a = temp;
        }

        int ans = a;
        return ans;
    }

    public static void getAllPrimeNumbers( int n ) {
        for(int i = 2; i < n; i ++) {
            if(isPrimeNumber(i)){
                System.out.println("Prime Number "+ i);
            }
        }
    }

    public static boolean isPrimeNumber ( int n ) {
        // String result = "";
        
        for (int i = 2; i*i < n; i++) {
            if( n % i == 0 ) {
                // System.out.println(i + " - Not a Prime Number " + n);
                return false;
            }
        }
        // System.out.println(n +" - A Prime Number ");
        return true;
    }

    public static String isEventOrOdd ( int n ) {
        String result = "";
        if (n % 2 == 0 ) {
            result = "Even";
        } else {
            result = "Odd";
        }
        return result;
    }

    public static boolean isPallendrom ( int n ) {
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
    // getAllPrimeNumbers(100);
    

    // System.out.println(isAmstrongNum(153));
    System.out.println(isPerfectNumber(496));

    // getAllPerfectNum(500);
    //    System.out.println(getFactiorialOfNumber(5));
    //    System.out.println(getLCMNumber(12, 18));
    //    System.out.println(findGCDNumber(78, 88));
    //    System.out.println(isPrimeNumber(16));
    //    System.out.println(isEventOrOdd(42));
    //    System.out.println(isPallendrom(31233213));
    //    System.out.println(getSumOfDigits(45286));
    //    System.out.println(getCountOfNumber(12345678));
    //    System.out.println(add(6, 5)); 
    //    System.out.println(subtract(6, 5));
    }
}
