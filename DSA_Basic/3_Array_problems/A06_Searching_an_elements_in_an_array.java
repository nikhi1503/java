package p3_Array_problems;

public class A06_Searching_an_elements_in_an_array {
    public static void main(String[] args) {
        
        int arr[]={2,4,30,20};
        int n=arr.length;
        SearchingElements(arr, n);
    }
    public static void SearchingElements(int arr[],int arr_size){
        int flag=0;
        int key=200;
        for(int i=0;i<arr_size;i++){
            if(arr[i]==key){
                flag=1;
                break;
            }
           

        }
        if(flag==1){
            System.out.println("element found");

        }
        else{
            System.out.println("Not found");
        }

    }
    
}
