import java.util.*;
class isalpha{
    public static void main(String[] args) {
          char n;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter character:");
    n=sc.next().charAt(0);
    if((n>='A' && n<='Z')||(n>='a' && n<='z')){
        System.out.println(n+ " is an alphabet");
    }
    else{
        System.out.println("No "+n+ " is not an alphabet");
    }
    }
  
}
