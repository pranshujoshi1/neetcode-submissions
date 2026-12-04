class Solution {
    public int maxProfit(int[] prices) {
        int ans = Integer.MIN_VALUE;
        int minBuy = Integer.MAX_VALUE;

        for(int i = 0; i < prices.length; i++){
            minBuy = Math.min(prices[i], minBuy);
            ans = Math.max(ans, prices[i] - minBuy);
        }
        return ans;
    }
}
