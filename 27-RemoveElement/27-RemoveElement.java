// Last updated: 12/28/2026, 5:37:47 PM
class Solution {
    public int removeElement(int[] nums, int val) {
        // 2 pointer approach
        int j = 0;
        for(int i =0; i<nums.length; i++){
            if(nums[i] != val){
                nums[j] = nums[i];
                j++;
            }
        }

        return j;
        
    }
}