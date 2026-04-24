import java.util.*;
class B{
    void check(String s){
        int i,j;
        boolean flag=true;
        for(i=0,j=s.length()-1;i<j;i++,j--){
            if(s.charAt(i)!=s.charAt(j)){
                    flag=false;
                    break;
            }
        }
        if(flag){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}
class A{
    public static void main(String[] args) {
        String s;
        Scanner sc=new Scanner(System.in);
        s=sc.nextLine();
        B obj=new B();
        obj.check(s);

    }
}