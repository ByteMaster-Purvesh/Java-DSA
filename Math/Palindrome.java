public class Palindrome {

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
    public static void main(String[] args) {
        System.out.println(isPallendrom(31233213));
    }
}
