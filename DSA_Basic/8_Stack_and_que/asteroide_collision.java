import java.util.*;
public class asteroide_collision{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter the number of asteroids ");
        int n=scanner.nextInt();
        int[] asteroids=new int[n];
        System.out.println("enter the asteroids ");
        for(int i=0;i<n;i++){
            asteroids[i]=scanner.nextInt();
        }
        int[] result=asteroideCollision(asteroids);
         System.out.println("arrray after collision "+Arrays.toString(result));
         scanner.close();

    }
    public static int[] asteroideCollision(int[] asteroids){
        Stack <Integer> st=new Stack<>();
        for(int asteroid:asteroids){
            boolean destroyed=false;
            while(!st.isEmpty() && asteroid<0 && st.peek()>0){
                if(st.peek()<-asteroid){
                    st.pop();
                    continue;
                }else if(st.peek()==-asteroid){
                    st.pop();
                }
                destroyed=true;
                break;

            }
            if(!destroyed){
                st.push(asteroid);
            }

        }
        int[] result=new int[st.size()];
        for(int i=st.size()-1;i>=0;i--){
            result[i]=st.pop();
        }
        return result;
    }

}