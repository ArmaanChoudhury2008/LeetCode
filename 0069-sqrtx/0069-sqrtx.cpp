class Solution {
public:
    int mySqrt(int x) 
    {
        long s = 0;
        long d = 0;
        if(x == 0 || x==1)
        {
            return x;
        }
        for(long i = 0; i<=x ; i++)
        {
            if(i*i > x)
            {
                return d;
            }
            d = i;
        }
        return d;
    }
};