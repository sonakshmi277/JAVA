class B{
    int[] ans(){
    int arr[][]=new int [][]{{1,29,3},{4,5,6},{7,8,9}};
    int[] a=new int[arr[0].length];
    int i,j;
    for(i=0;i<arr[0].length;i++){
        a[i]=arr[0][i];
    }
    for(i=1;i<arr.length;i++){
        for(j=0;j<arr[0].length;j++){
                a[j]=Math.max(a[j],arr[i][j]);
            }
    }
    return a;
}
}

class A{
    public static void main(String[] args) {
        B obj=new B();
        int[] an=obj.ans();
        int j;
        for(j=0;j<an.length;j++){
            System.out.println(an[j]);
        }      
    }
}