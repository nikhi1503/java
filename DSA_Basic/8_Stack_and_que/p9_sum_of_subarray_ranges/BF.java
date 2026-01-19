import java.util.*;
public class BF{
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Enetr the array size");
        int n=scanner.nextInt();
        int[] arr=new int[n];
        System.out.println("Eneter the array :");
        for(int i=0;i<n;i++){
            arr[i]=scanner.nextInt();
        }
        int result=ranges(arr);
        System.out.println("Ranges is:"+result);

        scanner.close();
    }
    public static int ranges(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            int largest=arr[i],smallest=arr[i];
            for(int j=i;j<arr.length;j++){
                largest=Math.max(largest,arr[j]);
                smallest=Math.min(smallest,arr[j]);
                sum=sum+(largest-smallest);
            }
        }
        return sum;

    }
}