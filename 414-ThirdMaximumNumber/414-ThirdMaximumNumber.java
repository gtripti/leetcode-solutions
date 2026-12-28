// Last updated: 12/28/2026, 5:36:43 PM
class Solution {
    public int thirdMax(int[] nums) {
        // Solution 1
        // Integer largest = null;
        // Integer secondLargest = null;
        // Integer thirdLargest = null;

        // for (int i = 0; i < nums.length; i++) {

        //     if (largest != null && nums[i] == largest ||
        //         secondLargest != null && nums[i] == secondLargest ||
        //         thirdLargest != null && nums[i] == thirdLargest) {
        //         continue;
        //     }

        //     if (largest == null || nums[i] > largest) {
        //         thirdLargest = secondLargest;
        //         secondLargest = largest;
        //         largest = nums[i];
        //     }
        //     else if (secondLargest == null || nums[i] > secondLargest) {
        //         thirdLargest = secondLargest;
        //         secondLargest = nums[i];
        //     }
        //     else if (thirdLargest == null || nums[i] > thirdLargest) {
        //         thirdLargest = nums[i];
        //     }
        // }

        // return thirdLargest == null ? largest : thirdLargest;


        // solution 2
        long largest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;
        long thirdLargest = Long.MIN_VALUE;

        for(int num: nums){
            if(num>largest){
                thirdLargest = secondLargest;
                secondLargest = largest;
                largest = (long) num;
            } else if(largest > num && num > secondLargest){
                thirdLargest = secondLargest;
                secondLargest = (long)num;
            } else if(secondLargest > num && num > thirdLargest){
                thirdLargest = (long)num;
            }
        }

        return thirdLargest != Long.MIN_VALUE ? (int)thirdLargest: (int)largest;        
    }
}