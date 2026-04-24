import java.util.*;

class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        Integer n = sc.nextInt();
        Integer d;
        d = n;
        Integer rev = 0;
        while (d != 0) {
            rev = rev * 10 + d % 10;
            d = d / 10;
        }
        if (rev.equals(n)) {
            System.out.println("Yesss");
        } else {
            System.out.println("No");
        }
    }
}