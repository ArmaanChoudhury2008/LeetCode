class Solution(object):
    def removeDuplicates(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        n=len(nums)
        if(n<1 or n>3*(10**4)):
            return 0
        nums.sort()
        k=1
        for i in range(1,n,1):
            if(nums[i-1]==nums[i]):
                nums[i-1]="_"
            else:
                k+=1
        nums.sort()
        return k
