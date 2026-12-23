class Solution {
    public int maxProfit(int[] prices) { 
    int minPrice = prices[0];
    int profit =0;
    int maxprofit=0;

    
    for(int i=0;i<prices.length;i++){
        
        profit=0;
        if (prices[i] < minPrice) {
        minPrice = prices[i];
}
      profit = prices[i] - minPrice;
      if (profit > maxprofit) {
      maxprofit = profit;
}
       
    }
    return maxprofit;







        
    }
}