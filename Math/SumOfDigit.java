public class SumOfDigit {
        public static int getSumOfDigits(int n) {
        int sum = 0;
        while ( n  != 0 ) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(getSumOfDigits(5697));
    }
}
