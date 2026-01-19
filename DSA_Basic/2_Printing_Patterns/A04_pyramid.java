package p2_Printing_Patterns;

public class A04_pyramid {
    public static void main(String[] args) {
        pyramid(5);
        
    }
    public static void pyramid(int num){
        for(int i=1;i<=num;i++){
            for(int j=1;j<=i;j++){
                    System.out.print("*");
            }
            System.out.println();
        }
        
    }
    
}
