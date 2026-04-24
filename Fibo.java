import java.util.*;

class A {
    public static void main(String[] args) {
        Integer n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter nth number");
        n = sc.nextInt();
        System.out.println();
        Integer a = 0;
        Integer b = 1;
        Integer s = 0;
        System.out.println(a);
        System.out.println(b);
        for (int i = 2; i < n; i++) {
            s = a + b;
            a = b;
            b = s;
            System.out.println(s);
        }
    }
}