

public class A01_string_length {
    
        public static void main(String[] args) {
            // Example string
            String str = "Hello, world!";
            
            // Call the method to find and print the length
            System.out.println("Length of the string: " + findStringLength(str));
        }
    
        // Method to find the length of the string
        public static int findStringLength(String str) {
            int length = 0;
    
            // Iterate through the string character by character
            for (char c : str.toCharArray()) {
                length++;
            }
    
            return length;
        }
    }
    
//The program using the for (char c : str.toCharArray()) loop is functional and straightforward, but it is not the most optimal solution when it comes to memory usage. Here's why:

//Memory Overhead of toCharArray():
//toCharArray() creates a new array of characters from the string, meaning it requires additional memory proportional to the length of the string (O(n) space complexity).
//For very long strings, this could be inefficient because you're duplicating the string in memory. 


//Optimal solution

//public class StringLength {
   // public static void main(String[] args) {
        // Example string
     //   String str = "Hello, world!";
        
        // Call the method to find and print the length
       // System.out.println("Length of the string: " + findStringLength(str));
   // }

    // Method to find the length of the string
    //public static int findStringLength(String str) {
      //  int length = 0;

        // Iterate through the string using index-based access
        //for (int i = 0; i < str.length(); i++) {
          //  length++;
        //}

        //return length;
    //}
//}

