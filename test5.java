public class test5{
    public static void main(String[] args) {
        int arr[][]={{1,2,3,9},
                     {6,5,8,88},
                    {11,22,33,64},
                    {78,89,45,63}};
for(int i=0;i<arr.length-1;i++){
    if (i==0) {
        for(int j=0;j<arr[i].length;j++){
            System.err.print(arr[i][j]+" ");
        }
        System.err.println();
    }else{
        System.err.println(arr[i][0]+"     "+arr[i][arr[i].length-1]);
    }
}
for(int k=3;k<4;k++){
    for(int l=0;l<arr[k].length;l++){
        System.out.print(arr[k][l]+" ");
    }
}
System.err.println();
    }
}