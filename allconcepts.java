class A
{   int num1;
    A(int num1){
        this.num1=num1;
        System.out.println("This is constructor 1 "+num1);

    }
    void dis1(int a,int b){
        System.out.println("This is method 1:"+(a+b));
    }
    void dis1(int a){
        System.out.println("This is method 2:"+a);
    }
    static void dis2(int b){
        System.out.println("This is static meth1");
    }
    
}
class B extends A{
    int num2;
    B(int num2){
        super(num2);
        this.num2=num2;
        System.out.println("This is constructor 2 "+num2);
    }
    static void dis2(int a){
        System.out.println("This is static meth2");
    }
}
class C{
    public static void main(String[] args) {
        B obj=new B(1);
        obj.dis1(11,12);
        obj.dis1(11);
        A.dis2(1);
        B.dis2(2);
    }
}