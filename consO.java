class A {
    int n;

    A() {
        System.out.println("Non-argument constructor");

    }

    A(int n) {
        System.out.println("Argument constructor");
        this.n = n;
    }

    A(A a) {
        System.out.println("Copy ");
        this.n = a.n;
    }

    void print() {
        System.out.println("n value is:" + n);
    }

}

class B {
    public static void main(String[] args) {
        A obj = new A();
        A obj2 = new A(2);
        A objN = new A(obj2);
        objN.print();

    }
}