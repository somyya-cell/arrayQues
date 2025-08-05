package arrayQues;
import java.util.*;
public class minHeight{
     public static int getMinDiff(int[] arr, int k) {
    	 int[] arr1 = {1, 5, 8, 10};
  
		Arrays.sort(arr1);
	    int n = arr1.length;
	    int min = arr1[0];
	    int max = arr1[n - 1];
	    int result = max - min;

	    for (int i = 0; i < n - 1; i++) {
	        int k1 = 2;
			int high = Math.max(arr1[i] + k1, arr1[n - 1] - k1);
	        int low = Math.min(arr1[0] + k1, arr1[i + 1] - k1);
	        if (low < 0) continue; //skip if negative number is given
	        result = Math.min(result, high - low);
	    }
	    return result;
	}
     public static void main(String[] args) {
    	 int[] arr1 = {1, 5, 8, 10};
    	 int k1 = 2;
    	 System.out.println("Min diff :  " + getMinDiff(arr1, k1));
     }
  }
	