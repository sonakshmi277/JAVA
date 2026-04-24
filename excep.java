class excepH extends Exception {
    public String toString() {
        return "Exception of negative numbers";
    }
}

class excep {
    int n, m, l, h, ans;

    excep(int n, int m) throws excepH {
        if (n < 0 || m < 0) {
            throw new excepH();
        }
        this.n = n;
        this.m = m;
    }

    int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    void lcm_hcf() {

        h = gcd(n, m);
        l = (n * m) / h;
        System.out.println("LCM is " + l + " HCF is " + h);
    }

    public static void main(String[] args) {
        try {
            excep obj1 = new excep(-2, 3);
            obj1.lcm_hcf();
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}