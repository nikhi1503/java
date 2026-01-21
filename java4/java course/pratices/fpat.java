public class fpat {
    public static void main(String[] args) {
        int n=5;
      
        int num=1;
        for(int i=1;i<=n;i++){
            
           
            for(int j=1;j<=n;j++){
                if(i-j>=0){
                    System.out.print(num+" ");
                    num++;
                }
               
          
            }
       
            System.out.println(); 
        }  
    }


}
