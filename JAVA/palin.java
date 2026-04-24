class A{
    public static void main(String[] args) {
         String c="Madam";
         c=c.toLowerCase();
         boolean flag=true;
         int i,j;
         for(i=0,j=c.length()-1;i<j;i++,j--){
            if(c.charAt(i)!=c.charAt(j)){
                flag=false;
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
