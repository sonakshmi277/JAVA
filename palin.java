import java.util.*;

class A {
    public static void main(String[] args) {
        String s;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        s = sc.nextLine();
        String gh = new StringBuilder(s).reverse().toString();
        if (s.equals(gh)) {
            System.out.println("Palin");
        } else {
            System.out.println("Not");
        }

    }
}
