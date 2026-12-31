class Solution {
public:
    int largestInteger(int n, int s) 
    {
        if(s > 9 * n)
            return -1;
        if(s == 0)
            return 0;
        int ans = 0;
        while(s >= 9)
        {
            ans = ans * 10 + 9;
            s -= 9;
        }
        if(s > 0)
            ans = ans * 10 + s;
        while(to_string(ans).length() < n)
        {
            ans *= 10;
        }
        return ans;
    }
};