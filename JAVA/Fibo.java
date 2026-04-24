public class Fibo {
    public static void main(String[] args) {
        int n=8;
        int a=0,b=1;
        System.out.println(a);
        System.out.println(b);
        int ct=2;
        while(ct!=n){
            int s=b;    
            b=a+b;
            a=s;
            System.out.println(b);
            ct+=1;

        }
}
    }
    
