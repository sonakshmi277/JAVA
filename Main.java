import java.util.Scanner;

class Prime extends Thread {
    int n;

    Prime(int n) {
        this.n = n;
    }

    public void run() {
        int cnt = 0, i = 2;
        while (cnt < n) {
            try {
                if (isPrime(i)) {
                    System.out.println((cnt + 1) + " prime no: " + i);
                    cnt++;
                    Thread.sleep(1000);
                }
                i++;
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

class Odd extends Thread {
    int n;

    Odd(int n) {
        this.n = n;
    }

    public void run() {
        int cnt = 0, i = 1;
        while (cnt < n) {
            try {
                if (i % 2 != 0) {
                    System.out.println((cnt + 1) + " odd no: " + i);
                    cnt++;
                    Thread.sleep(1050);
                }
                i++;
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

class Even extends Thread {
    int n;

    Even(int n) {
        this.n = n;
    }

    public void run() {
        int cnt = 0, i = 0;
        while (cnt < n) {
            try {
                if (i % 2 == 0) {
                    System.out.println((cnt + 1) + " even no: " + i);
                    cnt++;
                    Thread.sleep(1000);
                }
                i++;
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Prime p = new Prime(n);
        Odd o = new Odd(n);
        Even e = new Even(n);

        p.start();
        o.start();
        e.start();
    }
}