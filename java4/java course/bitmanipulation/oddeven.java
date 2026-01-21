package bitmanipulation;

public class oddeven {
    public static void oddoreven(int n){
        int bitmask=1;
        if((n & bitmask)==0){
            System.out.println("Even number ");

        }
        else{
            System.out.println("odd number ");
        }
    }
    //geting i th bit
    public static void getibit(int n ,int i){
        int bitmask= 1<<i;
        if((n&bitmask)==0){
            System.out.println("0");
                      
        }
        else{
            System.out.println("1");
            }
    }
    public static void main(String[] args) {
        // int number=3;
        // oddoreven(number);
    //    getibit(10,2);
    }
    
}
