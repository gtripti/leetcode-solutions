// Last updated: 12/28/2026, 5:37:10 PM
class Solution {
    public int singleNumber(int[] nums) {
        // XOR aaproach
        int result = 0;
        for(int num: nums){
            result = result ^ num;
        }
        return result;
    }
}