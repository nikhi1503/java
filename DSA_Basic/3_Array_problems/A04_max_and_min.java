public class A04_max_and_min {
    public static void main(String[] args) {
        int arr[]={-2,-3,0,26,-4,-5};
        int n=arr.length;
        largestandsmallestelement(arr, n);
        
    }
    public static void largestandsmallestelement(int arr[], int arr_size) {
        int large=arr[0];
        int small=arr[0];
        for(int i=1;i<arr_size;i++){
            if(arr[i]>large){
                large=arr[i];
            }
            if(arr[i]<small){
                small=arr[i];
            }
        }
        System.out.println("Largest of elements is "+large);
        System.out.println("Smallest of elements is "+small);
        
    }
    
}