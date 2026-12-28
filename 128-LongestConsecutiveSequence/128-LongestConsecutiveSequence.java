// Last updated: 12/28/2026, 5:37:11 PM
class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet();

        for(int num: nums){
            set.add(num);
        }

        int longest =0;
        for(int num: set){
            if(!set.contains(num-1)){// means num is the first element in the sequence
                int currentNum = num;
                int count = 1;
                while(set.contains(currentNum +1)){
                    currentNum++;
                    count ++;

                }
                longest = Math.max(longest, count);
            }
        }

        return longest;

        
    }
}