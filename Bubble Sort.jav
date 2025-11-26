package pack61;

public class BubbleSort {

	public static void main(String[] args) {
		
		
		int [] arr = {64,34,25,12,22,11,90};
		
		
		boolean swapped = true;
		
		while (swapped) {
			swapped = false ;
			
			for (int i = 0 ;i< arr.length-1;i++) {
				
				if(arr[i+1]>arr[i]) {
					swapped = true ;
					int temp = arr[i+1];
					arr[i+1]=arr[i];
					arr[i]= temp;
				}
			}
		}
	
				System.out.println("Sorted Array ");
				
				for (int i = 0;i<=arr.length-1;i++) {
					System.out.println((i+1)+". element "+arr[i]);
				}
	}

}
