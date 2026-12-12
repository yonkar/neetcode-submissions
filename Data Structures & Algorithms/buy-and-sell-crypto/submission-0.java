class Solution {
    public int maxProfit(int[] prices) {
                int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;;
        for(int i = 0;i<prices.length;i++){
            if(prices[i]<minPrice){
                minPrice = prices[i];
            }
            
            //on more improvement can be
            //minPrice =  Math.min(minPrice,prices[i]);
            maxProfit = Math.max(maxProfit,prices[i]-minPrice);
        }
        return maxProfit;
    }
}

//[10,1,5,6,7,1]

//left<right

//brutforce
// int maxprofit =  0
// 10 1 -neagaive value 
// condition if(prices[i] > prices [j=i+1]) -> increment index only

// i 1 j 5  if(prices[i] > prices [j=i+1]) 
//          if(prices[j]-pricesi) = 4 - currProft  
//          if(maxProfit<currProft) -> update else keep as it is Now 4
// i 1 j 6  --
//          -- 
//          if(maxProfit<currProft) -> update else keep as it is Now 5 


//          if(maxProfit<currProft) -> update else keep as it is Now 6

// i 5 j 671

// i 6 


