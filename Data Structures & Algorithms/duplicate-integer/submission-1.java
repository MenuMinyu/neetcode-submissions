class Solution {
    public boolean hasDuplicate(int[] nums) {
        //goal: select a number and find if the next nums are duplicate
        //use a loop to select a number
        //inner loop to iterate through numbers
        //if condition

        for(int i = 0; i < nums.length; i ++){
            for(int j = 0; j < nums.length; j++){
                if(i == j){
                    j = j;
                }
                else if(nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;
    }
}