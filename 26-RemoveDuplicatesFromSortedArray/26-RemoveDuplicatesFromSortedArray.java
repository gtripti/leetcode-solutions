// Last updated: 12/28/2026, 5:37:48 PM
class Solution {
    public int removeDuplicates(int[] nums) {
        // eg  = [1,1,2]
    // 1. 2 pointer approach - no extra space required
        int i = 0;
        for (int j=1; j<nums.length;j++){
            if(nums[i] != nums[j]){
                nums[i+1] = nums[j];
                i++;
            }
        }
        return i+1;

    //2. Set Approach - but requires extra space

    //     Set<Integer> arr = new HashSet();
    //     for(int i=0; i<nums.length; i++){
    //         arr.add(nums[i]);
    //     }

    //     int k =0;
    //     for (int num: arr){
    //         nums[k] = num;
    //         k++;
    //     }
    //     return k;
    }
}