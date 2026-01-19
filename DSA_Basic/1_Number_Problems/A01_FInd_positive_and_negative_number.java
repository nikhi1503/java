

public class A01_FInd_positive_and_negative_number {
    public static void main(String[] args) {
        findPositiveAndNegative(5);
    }

    public static void findPositiveAndNegative(int num){
        if(num == 0){
            System.out.print("Neither positive nor negative");
        } else if(num < 0){
            System.out.print("Negative");
        } else {
            System.out.print("Positive");
        }    
    }
}
