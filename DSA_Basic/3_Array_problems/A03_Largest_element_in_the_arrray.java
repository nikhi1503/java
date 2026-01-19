package p3_Array_problems;

public class A03_Largest_element_in_the_arrray {
    public static void main(String[] args) {
        int arr[]={-2,-3,0,-26,-4,-5};
        int n=arr.length;
        largestelement(arr, n);
        
    }
    public static void largestelement(int arr[], int arr_size) {
        int large=arr[0];
        for(int i=1;i<arr_size;i++){
            if(arr[i]>large){
                large=arr[i];
            }
            
        }
        System.out.println("Largest of elements is "+large);
        
    }
    
}
