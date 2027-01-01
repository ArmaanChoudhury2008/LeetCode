import math
class Solution(object):
    def minimumDifference(self, nums, k):
        nums.sort()
        small = 100000000000
        for i in range(0 , len(nums)-k+1):
            if((nums[i+k-1] - nums[i]) < small):
                small = nums[i+k-1] - nums[i]
        return small
        