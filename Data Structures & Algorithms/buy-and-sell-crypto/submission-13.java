class Solution {
    public int maxProfit(int[] prices) {
         int left =0;
         int right = 1;
         int maxProfit = 0;

         while(right<prices.length){
            int sum = prices[right] - prices[left];
            if(sum>maxProfit){
                maxProfit = sum;
            }
            if(prices[right]<prices[left]){
                left = right;
                right++;
            }else{
                right++;
            }
            
         }
         return maxProfit;


    }
}
