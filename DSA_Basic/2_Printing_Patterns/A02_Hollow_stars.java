package p2_Printing_Patterns;

public class A02_Hollow_stars {
    public static void main(String[] args) {
        hollow(6);
        
    }
    public static void hollow(int num) {
        for(int i=1;i<=num;i++){
            for(int j=1;j<=num;j++){
                if(i==1||j==1||i==num||j==num){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
        
    }
    
}
