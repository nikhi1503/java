import java.util.Scanner;

public class pat {

    public static void main(String[] args) {
        // Scanner sc= new Scanner(System.in);
        // int n=sc.nextInt();
        int n=5;
        // for(int i =1 ;i<=n;i++){
        //     for(int j=1;j<=(n-i+1);j++){
             

        //         System.out.print("*");
               
        //     }
        //     System.out.println();
        for(int line=1;line<=n;line++){
            for(int star=1;star<=line;star++){
                System.out.print(star);

            }
            System.out.println();
        }

        
}    }
