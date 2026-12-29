// Last updated: 12/29/2026, 5:05:24 PM
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> result = new ArrayList();

        // marking the numbers at the index for 0 to n
        for(int i =0; i<nums.length; i++){
            int index = Math.abs(nums[i]) -1;

            if(nums[index]>0){
                nums[index] = -nums[index];
            }
        }

        // positions which are left as positive is your answer
        for(int i=0;i<nums.length;i++){
            if(nums[i] > 0){
                result.add(i+1);
            }
        }

        return result;
        
    }
}