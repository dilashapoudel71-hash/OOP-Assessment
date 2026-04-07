package week3workshop;

public class Reversearray {
public static void main(String[] args) {
	int [] numbers = {12,42,65,76};
	System.out.println("The array elements in reverse order is :");
	for(int i = numbers.length-1;i>=0;i--) {
		System.out.println(numbers[i]);
	}
	
}
}
