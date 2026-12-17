class Solution {
    public int maxProfit(int[] prices) {
        
        int buy_price= Integer.MAX_VALUE;
        int profit=0;

        for(int price : prices)
        {
            if(price<buy_price)
            {
                buy_price=price;
            }
            else
            {
                profit=Math.max(profit,(price-buy_price));

            }
        }
        return profit;
    }
}