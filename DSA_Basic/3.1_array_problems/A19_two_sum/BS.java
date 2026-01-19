
import java.util.HashMap;



public class BS {

    public static void main(String args[]) {
        int n = 5;
        int[] arr = {};
        int target = 14;
        String ans = twoSum(n, arr, target);
        System.out.println("This is the answer for variant 1: " + ans);
    }
    public static String twoSum(int n,int arr[],int target) {
        HashMap <Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            int needed=target-arr[i];
            if(mp.containsKey(needed)){
                return "YES";
            }
            mp.put(arr[i],i);
        }
        return "NO";
        
    }


    
}

//O(N)
//O(N)