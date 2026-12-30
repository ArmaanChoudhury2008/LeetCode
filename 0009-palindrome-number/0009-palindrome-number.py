class Solution(object):
    def isPalindrome(self, x):
        """
        :type x: int
        :rtype: bool
        """
        if(x<pow(-2,31) or x>pow(2,31)-1):
            return 0
        x=str(x)
        r=x[::-1]
        if(r==(x)):
            return True
        return False
        