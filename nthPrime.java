class A {
    int n;

    void initi(int n) {
        this.n = n;
    }

    void nth() {
        int cnt = 0, num = 2, i, ans = 0;
        while (cnt != n) {
            for (i = 2; i <= (num / 2); i++) {
                if (num % i == 0) {
                    break;
                }
            }
            if (i > num / 2) {
                ans = num;
                cnt += 1;

            }
            num += 1;

        }
        System.out.println("nth prime number is:" + ans);

    }

}

class B {
    public static void main(String[] args) {
        A obj = new A();
        obj.initi(5);
        obj.nth();
    }
}