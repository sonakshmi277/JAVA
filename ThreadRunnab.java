class Odd implements Runnable {
    int n;

    Odd(int n) {
        this.n = n;
    }

    public void run() {
        int ct = 0, i = 1;
        try {
            while (ct < n) {
                if (i % 2 == 1) {
                    System.out.println((ct + 1) + " odd number " + i);
                    ct++;
                }
                i++;
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class Even implements Runnable {
    int n;

    Even(int n) {
        this.n = n;
    }

    public void run() {
        int ct = 0, i = 1;
        try {
            while (ct < n) {
                if (i % 2 == 0) {
                    System.out.println((ct + 1) + " even number " + i);
                    ct++;
                }
                i++;
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class Prime implements Runnable {
    int n;

    Prime(int n) {
        this.n = n;
    }

    boolean isPrime(int m) {
        if (m < 2) return false;
        for (int j = 2; j <= Math.sqrt(m); j++) {
            if (m % j == 0) {
                return false;
            }
        }
        return true;
    }

    public void run() {
        int ct = 0, i = 2;
        try {
            while (ct < n) {
                if (isPrime(i)) {
                    System.out.println((ct + 1) + " prime number: " + i);
                    ct++;
                }
                i++;
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class B {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Odd(5));
        Thread t2 = new Thread(new Even(5));
        Thread t3 = new Thread(new Prime(5));

        t1.start();
        t2.start();
        t3.start();
    }
}

