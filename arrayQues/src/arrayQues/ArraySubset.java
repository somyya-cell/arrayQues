package arrayQues;
import java.util.*;
public class ArraySubset {
	    public static boolean isSubset(int[] a, int[] b) {
	        Map<Integer, Integer> freqMap = new HashMap<>();

	        for (int num : a) {
	            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
	        }

	        for (int num : b) {
	            if (!freqMap.containsKey(num) || freqMap.get(num) == 0) {
	                return false;
	            }
	            freqMap.put(num, freqMap.get(num) - 1);
	        }
	        return true;
	    }
	    public static void main(String[] args) {
	        int[] a = {11, 7, 1, 13, 21, 3, 7, 3};
	        int[] b = {11, 3, 7, 1, 7};

	        System.out.println(isSubset(a, b)); 
	    }
	}

