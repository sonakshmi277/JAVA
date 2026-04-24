import java.util.*;
class Handle extends Exception{
    public String toString(){
        return "Exception arithmetic";
    }
}
class Excep{
    int n,m;
     int l,h;
    Excep(int n,int m) throws Handle{
        if(n<0 || m<0){
            throw new Handle();
        }
        this.n=n;
        this.m=m;
    }
    void lcm(){
        int n1,n2;
    n1=n;
    n2=m;
    while(n2!=0){
        int t=n2;
        n2=n1%n2;
        n1=t;
    }
  h=n1;
    l=(n*m)/h;
    System.out.println("LCM is:"+l);
    System.out.println("HCF is:"+h);}

  

    public static void main(String[] args) {
        int n,m;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n:");
        n=sc.nextInt();
        System.out.println("Enter m:");
        m=sc.nextInt();
        

        try{
        Excep obj=new Excep(n,m);
        obj.lcm();
        }
        catch (Exception e){
            System.out.println(e);
        }

        sc.close();
    }
    

}
