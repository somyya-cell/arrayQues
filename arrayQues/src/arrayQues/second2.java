package arrayQues;
import java.util.*;
public class second2 {
	
	    static int getSecondLargest(int[] arr) {
	        int n = arr.length;
	        Arrays.sort(arr); 
	        for (int i = n - 2; i >= 0; i--) {
	            
	            if (arr[i] != arr[n - 1]) {
	                return arr[i];
	            }
	        }
	        
	        return -1;
	    }

	    public static void main(String[] args) {
	        int[] arr = { 10, 60, 20, 80, 40, 90};
	        System.out.println(getSecondLargest(arr));
	    }
	}


