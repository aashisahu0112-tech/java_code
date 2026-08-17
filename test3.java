public class test3 {
    public static void main(String[] args) {
    int arr[][]={{1,2,3},
{21,12,34},
{11,22,33},};
for(int i=0;i<arr.length;i++){
    for(int j=0;j<arr[i].length;j++){
        if(i<=j){
            int temp =arr[i][j];
            arr[i][j]=arr[j][i];
            arr[j][i]=temp;
        }
    }
}
for(int[] element:arr){
    for(int value:element){
        System.err.println(value+" ");
    }
    System.out.println();
}
}
}

