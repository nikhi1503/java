package sorts;

public class select {
    public static void select(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            int minpos=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minpos]){
                    minpos=j;
                
                }

                
            }
            int temp=arr[i];
            arr[i]=arr[minpos];
            arr[minpos]=temp;

        }
    }

    public static void print(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[]={64,25,12,22,11};
        select(arr);
        print(arr);
        

 }

}

