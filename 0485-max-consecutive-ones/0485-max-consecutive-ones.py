class Solution:
    def findMaxConsecutiveOnes(self, nums: list[int]) -> int:
        maxi=0
        count=0
        for i in range(len(nums)):
            if nums[i]== 1:
                count +=1
            else:
                count=0
            maxi=max(maxi,count)
        return maxi