import java.util.*;

class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer n;
        Integer m;
        System.out.println("Enter 1st number:");
        n = sc.nextInt();
        System.out.println("Enter 2nd number:");
        m = sc.nextInt();
        n = n - m;
        m = m ^ n;
        n = n ^ m;
        System.out.println("1st number after swapping is:"+n);
        System.out.println("2nd number after swapping is:"+m);
    }
}