class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
         int low = 0;
        int high = matrix.length-1;
        int row  =-1;
        while(low<=high){
            int mid = low + (high-low)/2;

            if(matrix[mid][0]== target){
                return true;
            } else if (target > matrix[mid][0]) {
                row = mid;
                low = mid + 1;
            }else {
                high = mid - 1;
            }
        }

        // if x is smaller than all elements of mat[][]
        if (row == -1)
            return false;

        int left = 0;
        int[] rowArray =  matrix[row];
        int right = rowArray.length-1;
        while(left<=right){
            int mid = left + (right-left)/2;
            int middleElement = rowArray[mid];
            if(target == middleElement){
                return true;
            } else if (target>middleElement) {
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }

        return false;
    }
    }



//find the row 
//find the element