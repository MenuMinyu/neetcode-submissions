class Solution {
    public int[] twoSum(int[] nums, int target) {
        //goal focus on a number then iterate to find it's adding pair
        //use a for loop
        //use a nested loop to iterate
        //if it adds up return true

        for(int i = 0; i < nums.length; i++){

            for(int j = 0; j < nums.length; j++){
                if(i != j && nums[i] + nums[j] == target){
                    int[] a = {i,j};
                    return a;
                }
            }
        }
        int[] a = {0};
        return a;
    }
}
