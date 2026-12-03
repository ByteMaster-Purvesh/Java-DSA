public class CountOfNumber {
    public static int getCountOfNumber(int n) {
        int count = 0;

        while( n != 0) {
            int digit = n % 10;
            count++;
            n = n / 10;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(getCountOfNumber(78546));
    }
}
