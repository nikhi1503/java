package recurtion;

public class lastoccurence {
    public static int lastOcc(int arr[],int key,int i){
        if(i==arr.length){return -1;
        }
        int found =lastOcc(arr,key,i+1);
        if(found !=-1){
            return found;
        }
       if(arr[i]==key) {
        return i;
       }

        // if(found==-1&& arr[i]==key) return i;
        return found;

    }
    public static void main(String args[]){
        int key=1;
        int arr[]={1,2,3,4,5,1};
        System.out.println(lastOcc(arr,key,0));

    }
    
}
