

public class BF {
    public static void main(String args[]) {
        int n = 4;
        int m= 4;
        int[][] arr = {{1,2,3,4},
                     {5,6,7,8},
                     {9,10,11,12}
                    };
        int t = 6;
        search(arr,n,m,t);
    }
    public static boolean search(int[][] arr,int n,int m,int t){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++){
                if(arr[i][j]==t){
                    System.out.println("Found ");
                    return true;
                    
                }

            }
        }
        return false;
            
    }
}

