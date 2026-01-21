package arrays;

public class linearsearch {
	public static int linearSearch(int numbers[],int key) {
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i]==key) {
//				System.out.println("key is at index"+i);
				return i;
			}
		}
		
	return -1;
	}

	public static void main(String[] args) {
		int numbers[]= {2,1,3,4,5,34};
		int key=34;
		int index =	linearSearch(numbers,key);
		if(index==-1) {
			System.out.println("not found");
		}
		else {
			System.out.println("key is at index : "+index);
		}
	
	}

}
