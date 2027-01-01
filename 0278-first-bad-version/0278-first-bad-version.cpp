// The API isBadVersion is defined for you.
// bool isBadVersion(int version);

class Solution {
public:
    int firstBadVersion(int n) 
    {
        long left = 1;
        long right = n;
        long m;
        if(isBadVersion(left))
        {
            return left;
        }
        while(left<=right)
        {
            m = (left+right)/2 ;
            if(!isBadVersion(m))
            {
                left = m+1;
            }
            else
            {
            if(!isBadVersion(m-1))
                 return m;
            else
            {
                right = m-1;
            }
            }
        }
        return -1;
    }
};