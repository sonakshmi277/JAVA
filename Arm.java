import java.util.*;

class A {
    void arm(int a) {
        int d = a;
        int pow = 0;
        while (d != 0) {
            d = d / 10;
            pow += 1;
        }
        int sum = 0;
        d = a;
        while (d != 0) {
            int m = d % 10;
            sum += Math.pow(m, pow);
            d = d / 10;
        }
        if (sum == a) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

}

class B {
    public static void main(String[] args) {
        A obj = new A();
        System.out.println("Enter number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        obj.arm(n);
    }
}
