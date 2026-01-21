package oops;



public class constructor {
    //class and construstor name are same 
    //constructor not have any return type 
    //only once call 
    //memory allocation after call
/*
 TYPE OF CONSTRUCTOR
 Non parameterized 
 parameterized 
 copy construtor


 
 */

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name="nikhil";
        //System.out.println(s1.name);


    }
  static  class Student{
        String name;
        int usn;
        double salary; 
        Student(){
            this.name = name ;

        }


    }
    
    
}
