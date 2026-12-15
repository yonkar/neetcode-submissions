class Solution {

    //nums = [-1,0,2,4,6,8], target = 4
// brutforce (to compare each element with target)
   /*
    public int search(int[] nums, int target) {
        for(int i = 0;i<nums.length;i++){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;
    }
    */


    //but the array is already sorted
    public int search(int[] nums, int target) 
    {
        //divide search space into 2 halves
        int i = 0;
        int end = nums.length - 1;
        while(i<=end){
            int midIndex = (i + end)/2;
            if(nums[midIndex]==target){
                return midIndex;
            }

            //check if tartget element > middle element then increase start index to mid + 1
            if(target> nums[midIndex]){
                i = midIndex + 1;
            }
            //check if tartget element < middle element then set end index to mid - 1
            else{
                end = midIndex - 1;
            }
        }
        return -1;
    }

}


