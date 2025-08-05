package arrayQues;
import java.util.*;
public class consecutiveSequence {
	    public static int findLongestConseqSubseq(int[] arr) {
	        HashSet<Integer> set = new HashSet<>();
	        for (int num : arr)
	            set.add(num);
	        int maxLength = 0;
	        for (int num : arr) {
	            if (!set.contains(num - 1)) { 
	                int currentNum = num;
	                int length = 1;
	                while (set.contains(currentNum + 1)) {
	                    currentNum++;
	                    length++;
	                }
	               maxLength = Math.max(maxLength, length);
	            }
	        }
	        return maxLength;
	    }
	    public static void main(String[] args) {
	        int[] arr = {2, 6, 1, 9, 4, 5, 3};
	        System.out.println(findLongestConseqSubseq(arr)); 
	    }
	}
