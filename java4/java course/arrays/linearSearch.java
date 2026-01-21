package arrays;

public class linearSearch {
	public static int linearSearch(int number[],int key) {
		for(int i=0;i<=number.length;i++) {
			if(number[i]==key) {
//				System.out.println("key is at index"+i);
				return i;
			}
		}
		
	return -1;
	}

	public static void main(String[] args) {
		int number[]= {2,1,3,4,5,34}; 
		int key=54;
		int index=	linearSearch(number,key);
		if(index==-1) {
			System.out.println("not found");
		}
		else {
			System.out.println("key is at index"+index);
		}
	
	}

}
