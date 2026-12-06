class Solution {
    public int maxProfit(int[] prices) {
        //Goal: buy neetcoin low, sell high with a double loop to focus then iterate
        //on the ith day I will buy a coin
        //i'll then see how much it could be sold for the next days
        //if it's profitable I'll store the max profit
        //store the index of the coin i bought so far

        //int lowv, lowvi, maxv,i, j
        //if j == i ignore the loop
        //if lowv < prices[j] do a calculation prices[j] - lowv = maxv
        //only store the calculation if it's higher than the current maxv

        int lowv = 0;
        int maxv = 0;
        int i = 0;
        int j = 1;

        while(i < prices.length){

            while(j < prices.length){
                lowv = prices[i];
                if(lowv < prices[j]){
                     
                     if(prices[j] - lowv > maxv){
                        maxv = prices[j] - lowv;
                     }

                     
                }
                j++;
            }
            i++;
            j = i + 1;
        }

       return maxv;
        }
}
