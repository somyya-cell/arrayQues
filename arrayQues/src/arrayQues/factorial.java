package arrayQues;
import java.util.*;
public class factorial {
		    public static List<Integer> factorialDigits(int n) {
		        List<Integer> result = new ArrayList<>();
		        result.add(1); 
		        for (int i = 2; i <= n; i++) {
		            multiply(result, i);
		        }
		        Collections.reverse(result);
		        return result;
		    }
		    private static void multiply(List<Integer> result, int x) {
		       int carry = 0;
		        for (int i = 0; i < result.size(); i++) {
		            int product = result.get(i) * x + carry;
		            result.set(i, product % 10);
		            carry = product / 10;
		        }
		        while (carry > 0) {
		            result.add(carry % 10);
		            carry /= 10;
		        }
		    }
		    public static void main(String[] args) {
		        int n = 5;
		        System.out.println(factorialDigits(n)); 
		    }
		}
