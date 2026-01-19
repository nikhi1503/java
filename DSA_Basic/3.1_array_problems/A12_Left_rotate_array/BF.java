

public class BF {
    public static void main(String[] args) {
        int arr[]={2,3,4,5};
        int n=4;
        leftrotate(arr,n);


    }
    public static void leftrotate(int arr[],int n) {
        int temp[] = new int[n];
        for(int i=1;i<n;i++){
            temp[i-1]=arr[i];

        }
        temp[n-1]=arr[0];
        for(int i=0;i<n;i++){
            System.out.print(temp[i]+" ");

        }

        
    }
    
}
