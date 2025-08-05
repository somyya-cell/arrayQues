package arrayQues;

public class buySell {
		public static int maxProfit(int[] prices) {
		    int n = prices.length;
		    if (n == 0) return 0;
		    int[] leftProfits = new int[n]; 
		    int[] rightProfits = new int[n]; 
		    int minPrice = prices[0];
		    for (int i = 1; i < n; i++) {
		        leftProfits[i] = Math.max(leftProfits[i - 1], prices[i] - minPrice);
		        minPrice = Math.min(minPrice, prices[i]);
		    }

		    int maxPrice = prices[n - 1];
		    for (int i = n - 2; i >= 0; i--) {
		        rightProfits[i] = Math.max(rightProfits[i + 1], maxPrice - prices[i]);
		        maxPrice = Math.max(maxPrice, prices[i]);
		    }

		    int maxTotalProfit = 0;
		    for (int i = 0; i < n; i++) {
		        maxTotalProfit = Math.max(maxTotalProfit, leftProfits[i] + rightProfits[i]);
		    }

		    return maxTotalProfit;
		}
		public static void main(String[] args) {
			int[] prices = {3,3,5,0,0,3,1,4};
			System.out.println(maxProfit(prices));
		}
} 