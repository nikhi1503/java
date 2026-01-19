import java.util.*;
public class p6_nge{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter the number of elements:");
        int n=scanner.nextInt();
        int arr[]=new int[n];
        System.out.println("Enetr th array");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }
        int[] arr2=nextGreaterElement(arr);
        System.out.println("Next greater elements are:");
        for(int num:arr2){
            System.out.print(num+" ");

        }

       scanner.close(); 
    }
    public static int[] nextGreaterElement(int[] nums){
        int n=nums.length;
        int[] nge= new int[n];
        Stack <Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums[i]){
                st.pop();
            }
                
                if(i<n){
                    if(st.isEmpty()){
                        nge[i]=-1;
                    }
                    else{
                        nge[i]=st.peek();
                    }
                }
            
            st.push(nums[i]);
        }
        return nge;

    }
    
    

}

/* This above program is for simple array TC:O(2n) SC:o(2n)
for circular ineteger array replce i by i%n and i=2*n-1


For left minimal elemnt here is the program


public class Solution {
    public int[] prevSmaller(int[] A) {
        int n=A.length;
        int[] nge= new int[n];
        Stack <Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && st.peek()>=A[i]){
                st.pop();
            }
                
                if(i<n){
                    if(st.isEmpty()){
                        nge[i]=-1;
                    }
                    else{
                        nge[i]=st.peek();
                    }
                }
            
            st.push(A[i]);
        }
        return nge;

    }
}
s*/