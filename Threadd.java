import java.util.*;

class Odd extends Thread{
    int n,ct=0,i=1;
    Odd(int n){
        this.n=n;
    }
    public void run(){
    try{
    while(ct<n){
        if(i%2==1){
            System.out.println(ct+1+" odd number "+i);
            ct+=1;
        }
        i+=1;
        Thread.sleep(1000);
    }
}
catch(Exception e){
    System.out.println(e);
}

}


}

class Even extends Thread{
    int n,ct=0,i=1;
    Even(int n){
        this.n=n;
    }
    public void run(){
        try{
            while(ct<n){
                if(i%2==0){
                    System.out.println(ct+1+" even number "+i);
                    ct+=1;
                }
                i+=1;
                Thread.sleep(1000);
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }
}

class Prime extends Thread{
    int n;
    Prime(int n){
        this.n=n;
    }
    boolean isPrime(int m){

        int j;
        for(j=2;j<=Math.sqrt(m);j++){
            if(m%j==0){
                return false;
            }
        }
        return true;
    }
    public void run(){
    try{
    int ct=0,i=2;
    while(ct<n){
        if(isPrime(i)){
            System.out.println(ct+1+" prime is:"+i);
            ct+=1;
        }
        i+=1;
        Thread.sleep(1000);
    }
}catch(Exception e){
    System.out.println(e);
}
    }}

class B{
    public static void main(String[] args) {
        Odd obj1=new Odd(2);
        obj1.start();
        Even obj2=new Even(2);
        obj2.start();
        Prime obj3=new Prime(2);
        obj3.start();
    }
}

