
public class A04_swapping_number {
    public static void main(String[] args) {
        swap(4, 6);
        
    }
    public static void swap(int a,int b) {
        int temp =a;
        a=b;
        b=temp;
        System.out.println("After swapping value of a is "+a +"and b value is "+ b);

    }
    
}
