interface A {
    void dis();
}

class B implements A {
    public void dis() {
        System.out.println("He");
    }
}

class C {
    public static void main(String[] args) {
        B obj = new B();
        obj.dis();
    }
}