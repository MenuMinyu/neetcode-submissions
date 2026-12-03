class Solution {
    public boolean hasDuplicate(int[] nums) {
         //I need to find duplicates
         //numbers are served in an array
         //a way to solve this is to focus one a number
         //then look through every number in the array to see if it matches
         //if not go focus on the next number
         //if duplicate is found return true
         //else false

         for(int i = 0; i < nums.length; i++){
            int focusedNum = nums[i];
            for(int j = 0; j < nums.length; j++){
                if(j == i){
                    j = j;
                }
                else if(nums[j] == focusedNum){
                    return true;
                }
                
            }
         }
         return false;
    }
}