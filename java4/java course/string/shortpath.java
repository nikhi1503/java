package string;

public class shortpath {
    public static float  shortpath(String n){
        int x =0,y=0;
        for(int i=0;i<n.length();i++){
            int dir =n.charAt(i);
            if(dir=='n'){
                y++;
            }
            else if(dir=='s'){
                y--;
                }
                else if(dir=='w'){
                    x--;
                }
                else    {
                    x++;
                }
               
               
            }
            int X2=x*x;
            int y2=y*y;
            return (float)Math.sqrt(X2 + y2);


    } 
    public static void main(String[] args) {
        String s ="wneenesennn";
        System.out.println(shortpath(s));
    }

    
}
