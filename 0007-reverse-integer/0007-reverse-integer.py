class Solution(object):
    def reverse(self, x):
        """
        :type x: int
        :rtype: int
        """
        sign=1 if x>=0 else -1
        r=int(str(abs(x))[::-1])
        if(r<pow(-2,31) or r>pow(2,31)-1):
            return 0
        return sign*r
        