package p4_String_problems;

public class A02_Vowel_in_a_string {
    public static void main(String[] args) {
        String str="hello word";
        vowelInastring(str);
    }
    public static void vowelInastring(String str){
        int count=0;
        str=str.toLowerCase();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'){
                count++;
            }
        }
        System.out.println("Vowels is "+count);

    }
    
}
