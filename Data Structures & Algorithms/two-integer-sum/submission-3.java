class Solution {
    public int[] twoSum(int[] nums, int target) {
        //this question wants me to add up two numbers in an array to get
        //the target, if they match return the indexes
        //this can be done with a double for loop
        //outer loop selects a number
        //inner loop iterates
        int[] k = new int[2];
        for(int i = 0; i < nums.length; i++){

            for(int j = 0; j < nums.length; j++){
                if(i == j){
                    j = j;
                }
                else if(nums[i] + nums[j] == target){
                    k[0] = j;
                    k[1] = i;
                }
            }
        }
        return k;
    }
}
