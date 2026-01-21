public class butterfly {
    public static void main(String[] args) {
        int n =4;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            
            }
            int space=2*(n-i);
            for(int j=1;j<=2*(n-i);){
                System.out.print(" ");
                            }
                            for(int j=1;j<=i;j++){
                                System.out.print("*");
                           
                        }
            
        System.out.println();
}

}
}