class A implements Runnable{
    public void run(){
        int i;
        for(i=1;i<2;i++){
            System.out.println("Thread is running "+Thread.currentThread().getName());
        }
        
    }
}

class B{
    public static void main(String[] args) {
        A obj=new A();
        Thread obj2=new Thread(obj);
        Thread obj3=new Thread(obj);
        try{
        obj2.start();
        Thread.sleep(2000);
        obj3.start();
        
    }catch(InterruptedException e){
        System.out.println(e);
    }
}}