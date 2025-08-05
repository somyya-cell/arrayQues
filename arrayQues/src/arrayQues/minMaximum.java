package arrayQues;

public class minMaximum {
	
		    public static void main(String[] args) {
		        int[] arr = {3, 2, 1, 56, 10000, 167};
		        int min = arr[0], max = arr[0];//arr[0] the first element is considered to be the min or max
		        
		        for (int num : arr) {
		            if (num < min) min = num;
		            if (num > max) max = num;
		        }
		        
		        System.out.println("Minimum: " + min);
		        System.out.println("Maximum: " + max);
		    }
		}


		

