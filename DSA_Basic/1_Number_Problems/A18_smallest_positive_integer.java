import java.util.Arrays;
public class A18_smallest_positive_integer{
    public static void main(String[] args){
        int arr[]={1,2,3,10};
        smallestInteger(arr);

    }
    public static void smallestInteger(int[] arr){
        Arrays.sort(arr);
        int min=1;
        for(int i=0;i<arr.length;i++){
             
            if(arr[i]>min){
                System.out.println(min);
                break;
            }
            min=min+arr[i];
        }
    }
}