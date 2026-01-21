package recurtion;

public class firstoccurence {
    public static int fo(int arr[],int i,int key){
        if(i==arr.length-1) return -1;
        if(arr[i]==key)return i;
        return fo(arr,i+1,key);

    }
    public static void main(String args[]){
        int key=5;
        int arr[]={1,2,3,4,5,6};
        System.out.println(fo(arr,0,key));

    }
    
  }
