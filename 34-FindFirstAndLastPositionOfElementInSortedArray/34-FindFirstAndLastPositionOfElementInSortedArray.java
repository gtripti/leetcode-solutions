// Last updated: 12/28/2026, 5:37:40 PM
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findFirst(nums,target);
        int last = findLast(nums,target);

        return new int[]{first,last};
    }

    public int findFirst(int[] a, int target){
        int low = 0;
        int high = a.length -1;
        int first = -1;
        while(low <= high){
            int mid = (low+high)/2;
            if(a[mid] == target){
                first = mid;
                high = mid -1;// search on the left
            } else if(a[mid]<target){
                low = mid+1;
            } else{
                high = mid -1;
            }
        }
        return first;
    }

    public int findLast(int[] a, int target){
        int low =0;
        int high = a.length -1;
        int last = -1;
        while(low<=high){
            int mid = (low+high)/2;

            if(a[mid] == target){
                last = mid;
                low = mid +1; // search on the right
            } else if(a[mid]<target){
                low = mid +1;
            } else{
                high = mid -1;
            }
        }
        return last;
    }
}