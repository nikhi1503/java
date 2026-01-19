package p3_Array_problems;

public class A01_count_odd_and_even {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n =arr.length;
        CountingOddeven(arr, n);
        
    }
    public static void CountingOddeven(int arr[],int arr_size){
        int even=0;
        int odd=0;
        for(int i=0;i<arr_size;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Number of even is "+even );
        System.out.println("Number of odd is "+odd );
    }
    
}
