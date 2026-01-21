package patterns;

public class ihn {
    public static void invert_half_py_num(int n){
       
        for(int i = 1; i <= n; i++){
            // int x=1;
            for(int j = 1; j <=n; j++){
                if(i+j<=n+1){
                    System.out.print(j+" ");
                }
                else{
                    System.out.print(" ");
                }
                // x++;


    }
    System.out.println();
}
    }
    public static void main(String[] args) {
        invert_half_py_num(5);
    }
}
