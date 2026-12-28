// Last updated: 12/28/2026, 5:37:37 PM
class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum =0;
        int maxSum = Integer.MIN_VALUE;

        for(int num: nums){
            currentSum = Math.max(num, currentSum + num);
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum;
    }
}