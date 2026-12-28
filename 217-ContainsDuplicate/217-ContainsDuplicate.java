// Last updated: 12/28/2026, 5:36:55 PM
class Solution {
    public boolean containsDuplicate(int[] nums) {
        // 1. hash map method
        // HashMap<Integer, Integer> countMap = new HashMap();
        // for(int num: nums){
        //     if(countMap.containsKey(num)){
        //         return true;
        //     }
        //     countMap.put(num,1);
        // }

        // return false;
        // 2. hash set method
        HashSet<Integer> set = new HashSet();
        for(int num: nums){
            if(set.contains(num)){
                return true;
            }
            set.add(num);
        }
        return false;
        
    }
}