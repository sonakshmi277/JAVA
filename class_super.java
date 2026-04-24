class A{
    void dis(){
        System.out.println("Hello1");
    }
}
class B extends A{
    void dis1(){
        super.dis();
        System.out.println("Hello 67");
    }
}

class C{
    public static void main(String[] args) {
        B obj=new B();
        obj.dis1();
    }
}