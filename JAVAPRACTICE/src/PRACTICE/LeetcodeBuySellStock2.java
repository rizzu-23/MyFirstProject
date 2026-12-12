package PRACTICE;

public class LeetcodeBuySellStock2 {
	 public static int maxProfit(int[] prices) {
	        
	        int max_profit=0;
	        for(int i=0;i<prices.length-1;i++)
	        {
	            if(prices[i]<prices[i+1])
	            {
	                max_profit=max_profit+(prices[i+1]-prices[i]);
	            }
	        }
	        return max_profit;
	    }


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] prices= {7,1,5,3,6,4};
		System.out.println(maxProfit(prices));

	}

}
