
public class A01_n_and_boxes{
    public static void main(String[] args) {
        boxes(5);
        
    }
    public static void boxes(int num){
        for(int i=1;i<=num;i++){
            for(int j=1;j<=num;j++){
                System.out.print("x");
                
            }
            System.out.println();
        }
    }
}
