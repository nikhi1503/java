public class A04_Copy_string{
    public static void main(String[] args) {
        String str="hello";
        copystring(str);
       
        
    }
    public static void copystring(String str){
        String str2="";
        for(char i : str.toCharArray()){
            str2=str2+i;

        }
        System.out.println("copied string is " + str2);

        
    }
}

//can use this also  for(int i=0;i<str1.length();i++){