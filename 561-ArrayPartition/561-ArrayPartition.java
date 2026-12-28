// Last updated: 12/28/2026, 5:36:33 PM
class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int maxSum = 0;

        for(int i=0; i< nums.length; i+=2){
            maxSum = maxSum + nums[i];
        }
        return maxSum;
    }
}