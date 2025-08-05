package arrayQues;
import java.util.*;
public class AlternatePosNeg {
	    public static List<Integer> rearrange(int[] arr) {
	        List<Integer> pos = new ArrayList<>();
	        List<Integer> neg = new ArrayList<>();
	        for (int num : arr) {
	            if (num >= 0) pos.add(num); 
	            else neg.add(num);
	        }
	        List<Integer> result = new ArrayList<>();
	        int i = 0, j = 0;
	        boolean pickPositive = true;
	        while (i < pos.size() && j < neg.size()) {
	            if (pickPositive) result.add(pos.get(i++));
	            else result.add(neg.get(j++));
	            pickPositive = !pickPositive;
	        }
	        while (i < pos.size()) result.add(pos.get(i++));
	        while (j < neg.size()) result.add(neg.get(j++));
	        return result;
	    }
	    public static void main(String[] args) {
	        int[] arr = {9, 4, -2, -1, 5, 0, -5, -3, 2};
	        List<Integer> output = rearrange(arr);
	        System.out.println(output);
	    }
	}
