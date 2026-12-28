# Last updated: 12/28/2026, 5:36:32 PM
class Solution:
    def runningSum(self, nums: List[int]) -> List[int]:
        # sum = 0
        # result = []
        for i in range(1,len(nums)):
            nums[i] = nums[i-1] + nums[i]
        return nums