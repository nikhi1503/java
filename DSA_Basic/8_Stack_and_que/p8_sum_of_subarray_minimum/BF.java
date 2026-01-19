import java.util.*;
public  class BF{
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter the array size");
            int n=scanner.nextInt();
            int[] arr=new int[n];
            System.out.println("Enetr the array");
            for(int i=0;i<n;i++){
                arr[i]=scanner.nextInt();
            }
            int result=subarraymin(arr);
            System.out.println("Sum of min values of all subarrays: " + result);
        }
    }
    public static int subarraymin(int[] arr){
        int sum=0,mod=(int)(1e9+7);
        for(int i=0;i<arr.length;i++){
            int mini=arr[i];
            for(int j=i;j<arr.length;j++){
                mini=Math.min(mini,arr[j]);
                sum=(sum+mini)%mod;
            }
        }
        return sum;
    }

}