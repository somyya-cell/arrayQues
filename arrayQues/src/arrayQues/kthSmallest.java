package arrayQues;
import java.util.PriorityQueue;
public class kthSmallest {
	
	    public static int findKthSmallest(int[] arr, int k) {
	    	PriorityQueue<Integer> minHeap = new PriorityQueue<>();
                                    //create min-heap i.e the smallest element will always be at the front of the queue.
	        for (int num : arr) {
	            minHeap.add(num);//the current value of num to the minHeap.
	        }
	        for (int i = 1; i < k; i++) {
	            minHeap.poll();//This removes and returns the smallest element in the min-heap
	        }
	        return minHeap.peek();//Sends that smallest value back .
	    }

	    public static void main(String[] args) {
	        int[] arr1 = {7, 10, 4, 3, 20, 15};
	        int k1 = 3;
	        System.out.println("Output: " + findKthSmallest(arr1, k1)); 

	        int[] arr2 = {2, 3, 1, 20, 15};
	        int k2 = 4;
	        System.out.println("Output: " + findKthSmallest(arr2, k2)); 
	    }
	}


	


