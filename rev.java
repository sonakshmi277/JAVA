import java.util.*;

class D{
	public static void main (String[] args){
	String n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a sentence:");
	n=sc.nextLine();
	String[] words=n.split(" ");
	for(int i=0;i<words.length;i++){
	String g=words[i];
	String mg=new StringBuilder(g).reverse().toString();
	words[i]=mg;
	
	
}	
String j=String.join(" ",words);
System.out.println(j);

	
	
}}