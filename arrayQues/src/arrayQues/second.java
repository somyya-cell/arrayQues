package arrayQues;
import java.util.*;
public class second {
	public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(50);
        numbers.add(20);
        numbers.add(80);
        numbers.add(30);
        numbers.add(90);
        numbers.add(40);
        numbers.add(60);
        numbers.add(70);

        findSecondLargest(numbers);
    }
	public static void findSecondLargest(ArrayList<Integer> numbers) {
	    int max = Integer.MIN_VALUE;
	    int secondMax = Integer.MIN_VALUE;

	    for (int num : numbers) {
	        if (num > max) {
	            secondMax = max;
	            max = num;
	        } else if (num > secondMax && num != max) {
	            secondMax = num;
	        }
	    }

	    if (secondMax == Integer.MIN_VALUE) {
	        System.out.println("No second largest element exists.");
	    } else {
	        System.out.println("Second largest element is: " + secondMax);
	    }
	}

}
