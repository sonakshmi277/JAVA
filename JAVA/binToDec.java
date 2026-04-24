class A {
    String meth1(int num) {
        if (num == 0) {
            return "0";
        }

        String l = "";
        l += String.valueOf(num % 2);
        int r = num / 2;

        while (r != 0) {
            l += String.valueOf(r % 2);
            r = r / 2;
        }

        String binary = new StringBuilder(l).reverse().toString();
        return binary;
    }
}

class binToDec {
    public static void main(String[] args) {
        int n = 17;
        A obj = new A();
        String binary = obj.meth1(n);
        System.out.println(binary);
    }
}
