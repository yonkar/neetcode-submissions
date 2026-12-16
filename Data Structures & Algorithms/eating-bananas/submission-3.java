class Solution {
     public int minEatingSpeed(int[] piles, int h) {

        // Find maximum pile
        int maxPile = 0;

        for (int pile : piles) {
            maxPile = Math.max(maxPile, pile);
        }

        // Try every possible eating speed
        // for (int speed = 1; speed <= maxPile; speed++) {

      
        //     long hoursRequired = checkHours(piles, speed);

        //     // Return first valid (minimum) speed
        //     if (hoursRequired <= h) {
        //         return speed;
        //     }
        // }


        int low = 1;
        int high = maxPile;
        while(low<=high){
            int mid = low + (high-low)/2;

            long requiredHours = 0;
            for(int i = 0; i < piles.length ; i++){
                int currentHours=piles[i]/mid;
                if((piles[i]%mid)!=0){
                    currentHours++;
                }
                 requiredHours += currentHours; 
            }
            if(requiredHours<=h){
               high = mid -1;
            }else if (requiredHours>h){
                low = mid + 1;
            }
        }
        return low;
    }

    // public  long checkHours(int[] piles, int speed) {

    //     long hours = 0;

    //     for (int pile : piles) {

    //         int currentHours = pile / speed;

    //         // If remainder exists, one additional hour is needed
    //         if (pile % speed != 0) {
    //             currentHours++;
    //         }

    //         hours += currentHours;
    //     }

    //     return hours;
    // }
}

