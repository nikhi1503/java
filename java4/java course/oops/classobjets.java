package oops;

public class classobjets {
    public static void main(String[] args) {
        pen p1 =new pen(); // creating object name as p1
            p1.setcolour("blue");
            System.out.println(p1.colour);
            p1.settip(5);
            System.out.println(p1.tip);

                
    }
    //class
   static class pen {
    //objects
        String colour ;
        int tip ;
        

        void setcolour(String newcolour){
            colour=newcolour;

        }
        void settip(int newtip){
            tip=newtip;

        }
    }
    
}
