public class swap {
    public static void main(String[] args) {
        int n=2;
        int m=3;
         System.out.println("Value of n is "+n);
        System.out.println("Value of m is "+m);
        n=n^m;
        m=n^m;
        n=n^m;
        System.out.println("Swapped value of n is "+n);
        System.out.println("Swapped value of m is "+m);
    }
    

}
