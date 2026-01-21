package patterns;

public class floyd {
    public static void floyd(int n) {
        int counter=1;
        for(int i=1;i<=n;i++){
            // for(int j=1;j<=n;j++){
            //     if(i-j>=0){
            //         System.out.print(counter+" ");
            //         counter++;

            //     }
               
        for(int j=1;j<=i;j++){
            System.out.print(counter+" ");
            counter++;
        }
        System.out.println();
    }
}
public static void main(String[] args) {
    floyd(5);
}
    
}
