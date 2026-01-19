//Intuition:
//Even though we want to have just the second smallest and largest elements, we are still sorting the entire array for that and thus increasing the time complexity. Can we somehow try to not sort the array and still get our answer?

//Approach:
//Find the smallest and largest element in the array in a single traversal
//After this, we once again traverse the array and find an element that is just greater than the smallest element we just found.
//Similarly, we would find the largest element which is just smaller than the largest element we just found
//Indeed, this is our second smallest and second largest element.
package p3_Array_problems.A10_Find_second_largest_and_second_smallest;

public class BS {
    public static void main(String[] args) {
        int arr[]={1,4,2,3,6,7};
        int n=arr.length;
        secondlargestandsmallest(arr, n);

    }
    public static void secondlargestandsmallest(int arr[],int n) {
        if(n==0 || n==1){
            System.out.print("-1");
        }
        int large=arr[0], a;
        int small=arr[0], b;
        for(int i=0;i<n;i++){
            if(arr[i]>large){
                large=arr[i];
            }
            if(arr[i]<small){
                small=arr[i];
            }

        }
        
    }
    
}
