public class A02_Absolute_value_of_a_number {
    public static void main(String[] args) {
        AbsoluteValue(9);
        
    }
    public static void AbsoluteValue(int num){
        if(num<0){
            int abs = -num;
            System.out.println(abs);
        }
        else{
            System.out.println(num);
        }

    }
}
//Onother method is by using the formula
//  --> (n*(n+1))/2
    

