
import java.util.ArrayList;



public class BF {
    public static ArrayList<Integer> leaders(int arr[],int n){
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            boolean lead=true;
            for(int j=i+1;j<n;j++){
                if(arr[j]>arr[i]){
                    lead=false;
                    break;
                }
            }
            if(lead){
                ans.add(arr[i]);
            }

        }
        return ans;
    
    }
    public static void main(String[] args) {
        int arr[]={4,6,3,2,1};
        int n=arr.length;
        ArrayList<Integer> ans=leaders(arr,n);
        for(int i=0;i<ans.size();i++){
            System.out.println(ans.get(i)+" ");
        }
    }
}

//Time Complexity: O(N^2) { Since there are nested loops being used, at the worst case n^2 time would be consumed }.

//Space Complexity: O(N) { There is no extra space being used in this approach. But, a O(N) of space for ans array will be used in the worst case }.
