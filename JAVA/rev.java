class rev{
    public static void main(String[] args) {
        StringBuilder s=new StringBuilder("hello");
        String p="";
        for(int j=s.length()-1;j>=0;j--){
            p+=s.charAt(j);
        }
        System.out.println(p);
    }
}