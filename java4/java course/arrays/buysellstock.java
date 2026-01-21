package arrays;

public class buysellstock {
    public static int sellbuy(int prices[]){
        int n=prices.length;
        int buy=Integer.MAX_VALUE;
        int maxprofit=0;
        for(int i=0;i<n;i++){
            if(buy<prices[i]){
             int profit=prices[i]-buy;
             maxprofit=Math.max(maxprofit,profit);

                
            }
            else{
                buy=prices[i];

            }
            
    }
    return maxprofit;
    }
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        System.out.println(sellbuy(prices));
        }
    
}
