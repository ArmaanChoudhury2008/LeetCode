class Solution(object):
    def longestPalindrome(self, s):
        n = len(s)
        if n == 0:
            return ""
        dp = [[False]*n for i in range(n)]
        max_length = 0
        start = 0
        for i in range(n):
            dp[i][i] = True
            max_length = 1
        for i in range(n-1):
            if s[i] == s[i+1]:
                dp[i][i+1] = True
                max_length = 2
                start = i
        
        for length in range(3 , n+1):
            for i in range(n-length+1):
                j = i + length - 1

                if s[i] == s[j] and dp[i+1][j-1]:
                    dp[i][j] = True
                    if length > max_length:
                        max_length = length
                        start = i

        return s[start : start + max_length]


        