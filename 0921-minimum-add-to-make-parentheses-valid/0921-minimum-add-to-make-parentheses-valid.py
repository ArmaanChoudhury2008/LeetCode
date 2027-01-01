class Solution(object):
    def minAddToMakeValid(self, s):
        """
        :type s: str
        :rtype: int
        """
        openbrackets = 0
        minadd = 0
        for i in s:
            if i == '(':
                openbrackets+=1
            if i == ')' and openbrackets == 0:
                minadd+=1
            elif i == ')':
                openbrackets-=1
        return openbrackets+minadd
        