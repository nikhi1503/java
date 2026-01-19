import java.util.*;
public class Maximum_water_store{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the length of height");
        int n=scanner.nextInt();
        int[] height=new int[n];
        System.out.println("Enter the height");
        for(int i=0;i<n;i++){
            height[i]=scanner.nextInt();
        }
        int result=max_water(height);
        System.out.println("Max water stored is"+result);
        scanner.close();
    }
    public static int max_water(int height[]){
        int left=0,right=height.length-1,maxArea=0;
        while(left<right){
            int minHeight=Math.min(height[left],height[right]);
            int width=right-left;
            int area=width*minHeight;
            maxArea=Math.max(area,maxArea);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right++;
            }
        }
        return maxArea;
        



    }
}