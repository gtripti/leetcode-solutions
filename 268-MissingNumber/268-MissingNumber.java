// Last updated: 12/28/2026, 5:36:48 PM
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expectedSum = n*(n+1)/2;
        int actualSum =0;
        for(int num: nums){
            actualSum += num;
        }

        return expectedSum - actualSum;
    }
}