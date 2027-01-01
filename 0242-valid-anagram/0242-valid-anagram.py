class Solution(object):
    def isAnagram(self, s, t):
        """
        :type s: str
        :type t: str
        :rtype: bool
        """
        if(len(s)!=len(t)):
            return False
        if(len(s)<1 or len(t)>5*(10**4)):
            return 0
        return sorted(s)==sorted(t)
        