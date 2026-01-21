package oops;

import oops.inheritance.animal.fish;

public class inheritance {
    /*
     Inheritance i when properties & methods of base clas 
      are passed on to a derived class
     */
    public static void main(String[] args) {
        
        fish f1 = new fish();
        f1.eat();
    }
   static class animal{
        String colourl;
        void eat(){
            System.out.println("eats");
        }
        void breath(){
            System.out.println("breathes");
        }
      static  class fish extends animal{
            int fins;
            void swim(){
                System.out.println("swims in water");
            }
        }
    }
    
}
