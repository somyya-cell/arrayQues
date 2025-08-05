package arrayQues;

public class minMovesToPalindrome {
	    public static int minMovesToMakePalindrome(String s) {
	        char[] arr = s.toCharArray();
	        int left = 0, right = arr.length - 1;
	        int swaps = 0;

	        while (left < right) {
	            if (arr[left] == arr[right]) {
	                left++;
	                right--;
	            } else {
	                int k = right;
	                while (k > left && arr[k] != arr[left]) {
	                    k--;
	                }

	                if (k == left) { 
	                    swap(arr, left, left + 1);
	                    swaps++;
	                } else {
	                    for (int i = k; i < right; i++) {
	                        swap(arr, i, i + 1);
	                        swaps++;
	                    }
	                    left++;
	                    right--;
	                }
	            }
	        }
	        return swaps;
	    }

	    private static void swap(char[] arr, int i, int j) {
	        char temp = arr[i];
	        arr[i] = arr[j];
	        arr[j] = temp;
	    }

	    public static void main(String[] args) {
	        String s = "aabb";
	        System.out.println(minMovesToMakePalindrome(s));  
	    }
	}