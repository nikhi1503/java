package p2_Printing_Patterns;

public class A03_diagonal_printing {
    public static void main(String[] args) {
        diagonal(5);
        
    }
    public static void diagonal(int num){
        for(int i=1;i<=num;i++){
            for(int j=1;j<=num;j++){
                if(i==j||j+i==num+1){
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
    
    

