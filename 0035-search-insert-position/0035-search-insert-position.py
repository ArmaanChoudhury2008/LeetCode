class Solution(object):
    def searchInsert(self, nums, target):
        left = 0
        value = 0
        right = len(nums)-1
        while (left <= right):
            mid = (left+right)//2
            if nums[mid] == target:
                return mid
            elif nums[mid] > target:
                right = mid - 1
                value = right+1
            elif nums[mid] < target:
                left = mid + 1
                value = left
        return value