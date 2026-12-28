// Last updated: 12/28/2026, 5:36:46 PM
class Solution {
    public void moveZeroes(int[] nums) {
        // OPTIMIZED APPROACH
        int j= -1;
        for(int i= 0; i<nums.length;i++){
            if(nums[i] == 0){
                j=i;
                break;
            }
        }

        if(j== -1){
            return;
        }

        for(int i=j+1; i<nums.length; i++){
            if(nums[i] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }

        
        //BRUTE FORCE APPROACH
        // ArrayList<Integer> temp= new ArrayList<Integer>();
        // // getting all non zero numbers
        // for(int num: nums){
        //     if (num != 0){
        //         temp.add(num);
        //     }
        // }
        // // putting the non zero elements back to main array
        // for(int i=0;i<temp.size();i++){
        //     nums[i] = temp.get(i);
        // }

        // // appending the zeros at the end
        // int noOfNonZeros = temp.size();
        // for(int i = noOfNonZeros; i<nums.length;i++){
        //     nums[i] = 0;
        // }

        
    }
}