package arrayQues;
import java.util.*;
public class pushZero2 {
		    public static void pushZerosToEnd(int[] arr) {
	        int j = 0; 
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] != 0) {
	            	int temp = arr[j];
	                arr[j] = arr[i];
	                arr[i] = temp;
	                j++;
	            }
	        }
	    }
	    public static void printArray(int[] arr) {
	        for (int i = 0; i < arr.length; i++)
	            System.out.print(arr[i] + " ");
	        System.out.println();
	    }
	    public static void main(String[] args) {
	        int[] arr = {0, 1, 0, 3, 2, 4, 5, 0};
	        System.out.println("Original array:");
	        printArray(arr);
	        pushZerosToEnd(arr);
	        System.out.println("Array after pushing zeros to the end:");
	        printArray(arr);
	    }
	}


