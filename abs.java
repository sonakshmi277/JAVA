abstract class A {
    String name;
    abstract void dis();
    A(String name){
        this.name=name;
        System.out.println("hello "+name);
    }
}

class B extends A {
    B(String name){
        super(name);
        System.out.println("cons called");
    }
    void dis() {
        System.out.println("Hello");
    }
    
}

class C {
    public static void main(String[] args) {
        B obj = new B("sona");
        obj.dis();
    }
}