public class A02_Sum_of_the_elements{
    public static void main(String[] args) {
        int arr[]={2,3,4,5};
        int n=arr.length;
        sumofelements(arr, n);
        
    }
    public static void sumofelements(int arr[], int arr_size) {
        int sum=0;
        for(int i=0;i<arr_size;i++){
            sum=sum+arr[i];
        }
        System.out.println("Sum of elements is "+sum);
        
    }
}