package arrayQues;

public class threeWayPartitioning {

	    public static boolean partitionArray(int[] arr, int a, int b) {
	        if (arr == null || arr.length == 0) return false;

	        int low = 0, mid = 0, high = arr.length - 1;

	        while (mid <= high) {
	            if (arr[mid] < a) {
	                swap(arr, low++, mid++);
	            } else if (arr[mid] > b) {
	                swap(arr, mid, high--);
	            } else {
	                mid++;
	            }
	        }
	        return true;
	    }

	    private static void swap(int[] arr, int i, int j) {
	        int temp = arr[i];
	        arr[i] = arr[j];
	        arr[j] = temp;
	    }

	    public static void main(String[] args) {
	        int[] arr = {1, 2, 3, 3, 4};
	        int a = 1, b = 2;
	        if (partitionArray(arr, a, b)) {
	            System.out.println("true");
	            for (int num : arr) System.out.print(num + " ");
	        } else {
	            System.out.println("false");
	        }
	    }
	}
