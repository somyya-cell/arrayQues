package arrayQues;

public class sort012 {
		    public static void sort012(int[] arr) {
	        int low = 0, mid = 0, high = arr.length - 1;
	        while (mid <= high) {
	            if (arr[mid] == 0) {
	                swap(arr, low, mid);//often used when rearranging elements to move smaller/larger values into the right places.
	                low++;
	                mid++;
	            } else if (arr[mid] == 1) {
	                mid++;
	            } else {
	                swap(arr, mid, high);
	                high--;
	            }
	        }
	    }
	    private static void swap(int[] arr, int i, int j) {
	        int temp = arr[i];
	        arr[i] = arr[j];
	        arr[j] = temp;
	    }
	    public static void printArray(int[] arr) {
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	        System.out.println();
	    }

	    public static void main(String[] args) {
	        int[] arr = {0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 0, 1};
	        sort012(arr);
	        printArray(arr); 
	    }
	}
