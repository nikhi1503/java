package p4_String_problems;

public class A03_compare_two_string {
    public static void main(String[] args) {
        String str1="Hello";
        String str2="Hello";
        comparing(str1, str2);
    }
    public static void comparing(String str1,String str2) {
        int flag=0;
        for(int i=0;i<str1.length();i++){
            if(str1.charAt(i)!=str2.charAt(i) ){
                flag=1;
             break;


            }
            
        }
        if(flag==0){
            System.out.println("Yes");
         }
         else{
            System.out.println("No");
         }    
         

    }
    
}
//we can use string1.equals(string2)
