class Solution(object):
    def plusOne(self, digits):
        """
        :type digits: List[int]
        :rtype: List[int]
        """
        n=len(digits)
        if(1<=n<=100):
            if(n>1 and digits[0]==0):
                return 0
            for i in range(n-1,-1,-1):
                if(digits[i]>10 or digits[i]<0):
                    return 0
                if(digits[i]<9):
                    digits[i]+=1
                    return digits
                else:
                    digits[i]=0
        else:
            return 0
        digits.insert(0,1)
        return digits
                
        