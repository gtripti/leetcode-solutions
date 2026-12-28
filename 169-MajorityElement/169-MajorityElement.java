// Last updated: 12/28/2026, 5:36:58 PM
class Solution {
    public int majorityElement(int[] nums) {
        
        // 1. Using map to maintain the num and count
        // Map<Integer, Integer> countMap = new HashMap();
        // for(int num : nums){
        //     countMap.put(num, countMap.getOrDefault(num,0)+1);

        //     if(countMap.get(num) > nums.length/2){
        //         return num;
        //     } 
        // }
        // return -1;

        // 2. Voting algorithm
        // Logic: count = candidate votes minus opposing votes

        int count =0;
        int candidate = 0;

        for (int num: nums){
            if(count == 0){
                candidate = num;
            }

            if(num == candidate){
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }
}