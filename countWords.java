import java.util.*;

class A {
    public static void main(String[] args) {
        Integer ct = 0;
        Scanner sc = new Scanner(System.in);
        String st;
        System.out.println("Enter the sentence");
        st = sc.nextLine();
        String[] spi = st.split(" ");
        ct = spi.length;
        System.out.println("number of words is:" + ct);

    }
}