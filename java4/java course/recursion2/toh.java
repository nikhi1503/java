package recursion2;

public class toh {
    public static void toh(int n,int a,int c,int b){
        if(n==0)return ;
        toh(n-1,a,b,c);
            System.out.println("moving " +n+"th disk  move from "+a+ " to " +c);
        toh(n-1,b,c,a);

    }
    public static void main (String argv[]){
        toh(3,10,30,20);
    }
}
