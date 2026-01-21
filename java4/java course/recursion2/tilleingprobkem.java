package recursion2;

public class tilleingprobkem {
    public static int tillingproblem(int num){
        //base case
        if(num==1||num==0)return 1;
        //working 
        // vertical
        int fnm1= tillingproblem(num-1);
        //horizonatal
        int fnm2=tillingproblem(num-2);
        int fn =fnm1+fnm2;

        return fn;
    } 

    public static void main(String args[]){
        int num=4;
       System.out.println(tillingproblem(num)) ;
    }
    
}
