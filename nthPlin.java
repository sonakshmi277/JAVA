import java.util.*;

class A {
    int n;

    A(int n) {
        this.n = n;
    }

    void nth() {
        int d = 0;
        int ct = 0, num = 1, ans = 0;
        while (ct != n) {
            d = num;
            int s = 0;
            while (d != 0) {
                s = s * 10 + d % 10;
                d = d / 10;
            }
            if (s == num) {
                ct += 1;
                ans = num;
            }

            num += 1;
        }
        System.out.println("Ans is:" + ans);
    }

}

class B {
    public static void main(String[] args) {
        int m;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        m = sc.nextInt();

        A obj = new A(m);
        obj.nth();
    }
}