package p3_Array_problems;

public class A08_Maximum_number {
    public static int largest(int[] arr) {
        // code here
        int max_ele=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max_ele){
                max_ele=arr[i];
            }
        }
        return max_ele;
    }
    
}
