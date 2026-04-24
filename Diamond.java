interface A{
    void meth1();
}
interface B extends A{
    void meth2();
}
interface C extends A{
    void meth3();
}

class D implements B,C{
    public void meth1(){
        System.out.println("Overriden meth1");
    }
    public void meth2(){
        System.out.println("Overriden meth2");
    }
    public void meth3(){
        System.out.println("Overriden meth3");
    }
    public static void main(String[] args) {
        D obj=new D();
        obj.meth1();
        obj.meth2();
        obj.meth3();
    }

}