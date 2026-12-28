// Last updated: 12/28/2026, 5:36:59 PM
class Solution {
    public int findMin(int[] nums) {
        int ans = Integer.MAX_VALUE;
        int n = nums.length;
        int low =0; int high = n-1;
        while(low<= high){
            int mid = (low+high)/2;
            // check if left half is sorted or not
            if(nums[low] < nums[high]){
                ans = Math.min(ans, nums[low]);
                break;
            }
            if(nums[low] <= nums[mid]){
                ans = Math.min(ans, nums[low]);
                low = mid+1;
            } else{
                ans = Math.min(ans, nums[mid]);
                high = mid -1;
            }
        }
        return ans;
    }
}