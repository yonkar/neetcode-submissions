class Solution {
    public boolean isPalindrome(String s) {
       s = s.toLowerCase();
       char[] arr = s.toCharArray();
       int left = 0;
       int right = arr.length - 1;
       while(left<right){

        //left<right is imp in below while as it check earlier
        while(left < right && !Character.isLetterOrDigit(arr[left])) left++;
        while(left <right && !Character.isLetterOrDigit(arr[right])) right--;
        if(arr[left]!=arr[right]){
            return false;
        }
        left++;
        right--;
       }
       return true;
    }
}


//s = .?
//1 arr[left] = . and arr[right] = ?


//to convert string into char array (exclude spaces)
 
//for eg. madam
//1 pointer from left

//2 poointer from rigght

//check if left element  = right element if not immediately return false at end return true