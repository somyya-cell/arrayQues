package arrayQues;
import java.util.*;
public class largest1 {
	    public static List<Integer> get3largest(int[] arr) {
	        int fst = Integer.MIN_VALUE, sec = Integer.MIN_VALUE, thd = Integer.MIN_VALUE;
	        for (int x : arr) {
	   	            if (x > fst) {
	                thd = sec;
	                sec = fst;
	                fst = x;
	            }
	  	            else if (x > sec && x != fst) {
	                thd = sec;
	                sec = x;
	            }
	         
	            else if (x > thd && x != sec && x != fst) {
	                thd = x;
	            }
	        }
	        List<Integer> res = new ArrayList<>();
	        if (fst == Integer.MIN_VALUE) return res;
	        res.add(fst);
	        if (sec == Integer.MIN_VALUE) return res;
	        res.add(sec);
	        if (thd == Integer.MIN_VALUE) return res;
	        res.add(thd);
	        return res;
	    }
	    public static void main(String[] args) {
	        int[] arr = {10, 90, 30, 80, 70};
	        List<Integer> res = get3largest(arr);
	        for (int x : res) {
	            System.out.print(x + " ");
	        }
	        System.out.println();
	    }
	}


