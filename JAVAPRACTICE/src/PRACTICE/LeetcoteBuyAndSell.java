package PRACTICE;

public class LeetcoteBuyAndSell {
	public static  int maxProfit(int[] prices) {
        int n=prices.length;
        int max_profit=0;
        int buy_price=prices[0];
        for(int i=1;i<n;i++)
        {
            int curr_profit=prices[i]-buy_price;
            if(curr_profit>max_profit)
            {
                max_profit=curr_profit;
            }
            if(prices[i]<buy_price)
            {
                buy_price=prices[i];
            }
        }
        return max_profit;
	}
        

	public static void main(String[] args) {
		int[] prices= {7,6,4,3,1};
		System.out.println(maxProfit(prices));
		// TODO Auto-generated method stub

	}

}
