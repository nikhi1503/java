package p3_Array_problems;

public class A05_reversing_an_arrray {
    public static void main(String[] args) {
        int arr[]={-2,-3,0,26,-4,-5};
        int n=arr.length;
        reverse(arr, n);
        
    }
    public static void reverse(int arr[], int n) {
        int end=n-1;
        int temp;
        for(int i=0;i<n/2;i++){
            temp=arr[i];
            arr[i]=arr[end-i];
            arr[end-i]=temp;
            
            
        }
        for (int i = 0; i < n; i++) {
             System.out.print(arr[ i ]+" ");
        }
    }    
    
}
