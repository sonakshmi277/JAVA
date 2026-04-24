public class lcm {
    public static void main(String[] args) {
        int n=6;
        int n1=n;
        int m1;
        int m=144;
        m1=m;
        while(m!=0){
            int t=m;
            m=n%m;
            n=t;
        }
        int hcf=n;
        int l=(n1*m1)/hcf;
        System.out.println("LCM is "+l);
    }
    
}
