class Solution:
    def findErrorNums(self, nums: list[int]) -> list[int]:
        #res[]
        n=len(nums)
        total=n*(n+1)//2
        original=sum(nums)
        duplicate = original - sum(set(nums))
        missing = total - original + duplicate

        return [duplicate, missing]
        