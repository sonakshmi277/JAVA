import java.util.*;

class PrimePalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();

        int primeCount = 0, palinCount = 0;
        int num = 1;

        while (primeCount < n || palinCount < n) {
            // Prime check
            if (primeCount < n) {
                if (isPrime(num)) {
                    primeCount++;
                    System.out.println(primeCount + " prime number " + num);
                }
            }

            // Palindrome check
            if (palinCount < n) {
                if (isPalindrome(num)) {
                    palinCount++;
                    System.out.println(palinCount + " palindrome number " + num);
                }
            }

            num++;
        }
    }

    // Function to check prime
    static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Function to check palindrome
    static boolean isPalindrome(int num) {
        int d = num, rev = 0;
        while (d != 0) {
            rev = rev * 10 + (d % 10);
            d /= 10;
        }
        return rev == num;
    }
}
