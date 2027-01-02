class Solution {
public:
    vector<int> shuffle(vector<int>& nums, int n) 
    {
        int length = nums.size();
        vector<int> x;
        vector<int> y;
        for(int i = 0 ; i < n ; i++)
        {
            x.push_back(nums[i]);
            y.push_back(nums[n+i]);
        }
        vector<int> shuffled;
        int count = 0;
        for(int i = 0 ; i < length ; i+=2)
        {
            shuffled.push_back(x[count]);
            shuffled.push_back(y[count]);
            count++;
        }
        return shuffled;
    }
};