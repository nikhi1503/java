package p3_Array_problems;

public class A11_Linear_search {
    

        
        public static void main(String[] args)
        {
            int arr[]={1,2,3,4,5};
            int num = 4;
            int n = 5;
            search(arr,n,num);
        
        }
            public static int search(int arr[],int n,int num)
        {
            int i;
            for(i=0;i<n;i++)
            {
                if(arr[i]==num)
                return i;
            }
            return -1;
        }
    
}
    

