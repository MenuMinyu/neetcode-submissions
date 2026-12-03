class Solution {
    public int[] twoSum(int[] nums, int target) {
        //first loop, goes through array
        //second loop must chose a num then iterate through the array to find target while not choosing it's own index

        for (int i = 0; i < nums.length; i++){


            for(int j = 0; j < nums.length; j++){
                if(nums[i] + nums[j] == target && i != j){
                    int[] array = {i,j};
                    return array;
                }
            }
        }
        int[] arr = {0,0};
        return arr;
    }
}
