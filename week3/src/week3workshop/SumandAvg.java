package week3workshop;

public class SumandAvg {
	public static void main (String[] args) {
		float [] arr = {5.6f, 4.8f, 9.8f};
		float total = 0;
		for( float num:arr) {
			total+=num;
		}
		int size = arr.length;
		float avg = total/size;
		System.out.println("The sum of array elements is "  +total);
		System.out.println("The average of array elements is "  +avg);
	}

}
