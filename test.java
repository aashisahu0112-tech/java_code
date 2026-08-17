 //current element
public class test{
    static int num(int n,int count){
        if (n==0) {
            return count;
        }else{
            count++;
            return num(n/10, count);
        }
    }
    public static void main(String[] args) {
        int n=1255252;
        int count =0;
        int result =num(n,0);
        System.err.println(result);
    }
}
