class A {
    void meth1(int n, int m) {
        System.out.println("Addition " + (n + m));

    }

    void meth1(int n, double m) {
        System.out.println("Addition " + (n + m));
    }

    void meth1(double m, int n) {
        System.out.println("Addition " + (n + m));
    }
}

class B {
    public static void main(String[] args) {
        A ob = new A();
        ob.meth1(2, 3); // Addition 5
        ob.meth1(2, 4.0); // Addition 6.0
        ob.meth1(3.0, 4); // Addition 7.0
    }
}
