
package arrays;
import java.util.*;

public class basics {

	public static void main(String[] args) {
		//datatype nameof aarray=new datatype
		int marks[]=new int[50];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the phy marks");
		marks[0]=sc.nextInt();
		System.out.println("Enter the chemistry marks");
		marks[1]=sc.nextInt();
		System.out.println("Enter the maths marks");
		marks[2]=sc.nextInt();
		
		System.out.println("phy "+marks[0]);
		System.out.println("che "+marks[1]);
		System.out.println("maths "+marks[2]);
		int per=(marks[0]+marks[1]+marks[2])/3;
		System.out.println("total % of marks"+per);

	}

}
