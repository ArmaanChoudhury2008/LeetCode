class Solution(object):
    def fib(self, n):
        """
        :type n: int
        :rtype: int
        """
        if(n<0 or n>30): return 0
        phi=(1+5**0.5)/2
        return int(round((phi**n)/5**0.5))