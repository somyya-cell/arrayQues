package arrayQues;
import java.util.*;
public class largest {     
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
	        findThreeLargest(numbers);
	    }
	    public static void findThreeLargest(ArrayList<Integer> numbers) {
	   	        if (numbers.size() < 3) {
	            System.out.println("ArrayList must have at least three elements.");
	            return;
	        }

	        Collections.sort(numbers, Collections.reverseOrder());

	        System.out.println("Three largest numbers are:");
	        for (int i = 0; i < 3; i++) {
	            System.out.println((i + 1) + ". " + numbers.get(i));
	        }
	    }
	}


