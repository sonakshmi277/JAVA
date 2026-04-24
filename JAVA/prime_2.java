import java.util.*;

class A {
    boolean is_prime(int m) {
        if (m < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(m); i++) {
            if (m % i == 0) {
                return false;
            }
        }
        return true;
    }

    String prime(int num) {
        if (num <= 3) return "No";
        for (int i = 2; i <= num / 2; i++) {
            if (is_prime(i) && is_prime(num - i)) {
                return "Yes, " + num + " = " + i + " + " + (num - i);
            }
        }
        return "No";
    }
}

public class prime_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        A obj = new A();
        System.out.println(obj.prime(n));
        sc.close();
    }
}
