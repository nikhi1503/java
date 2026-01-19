import java.util.*;

public class S1 {
    public static void main(String[] args) {
        int n = 10, m = 7;
        int arr1[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int arr2[] = {2, 3, 4, 4, 5, 11, 12};
        ArrayList<Integer> Union = FindUnion(arr1, arr2, n, m);
        System.out.println("Union of arr1 and arr2 is ");
        for (int val: Union)
          System.out.print(val+" ");
    }
    static ArrayList<Integer> FindUnion(int arr1[],int arr2[],int n,int m){
        HashSet <Integer> s=new HashSet<>();
        ArrayList <Integer> Union=new ArrayList<>();
        for (int i = 0; i < n; i++) {
            s.add(arr1[i]);
            
        }
        for (int i = 0; i < m; i++) {
           s.add(arr2[i]); 
        }
        for(int it:s){
            Union.add(it);
        }
        return Union;
    }
    

    
}


//Time Compleixty : O( (m+n)log(m+n) ) . Inserting an element in a set takes logN time, where N is no of elements in the set. At max set can store m+n elements {when there are no common elements and elements in arr,arr2 are distntict}. So Inserting m+n th element takes log(m+n) time. Upon approximation across inserting all elements in worst, it would take O((m+n)log(m+n) time.
//Space Complexity : O(m+n) {If Space of Union ArrayList is considered} 

//O(1) {If Space of union ArrayList is not considered}