
class Solution(object):
    def minimumDistance(self, nums):
        d = {}

        for i, val in enumerate(nums):
            if val not in d:
                d[val] = []
            d[val].append(i)

        minimum = float('inf')

        for key in d:
            indices = d[key]

            for i in range(len(indices) - 2):
                value = 2 * (indices[i + 2] - indices[i])

                minimum = min(minimum, value)

        if minimum == float('inf'):
            return -1

        return minimum
