
class B {
    int a = 2;
    static int b = 3;
    static void meth(){
        System.out.println(b);
    }

    public static void main(String[] args) {
        B obj=new B();
        System.out.println(obj.a);
        
    }
        
}