class Solution:
    def smallerNumbersThanCurrent(self, nums: list[int]) -> list[int]:
        res=[]
        #count=0
        for i in range(len(nums)):
            count=0
            for j in range(len(nums)):
                if i!=j:
                    if nums[j]<nums[i]:
                        count=count+1
            res.append(count)
        return res
