class Solution {
    public int xorAfterQueries(int[] nums, int[][] queries) 
    {
        int MOD=(int)Math.pow(10,9)+7;
        for(int i=0;i<queries.length;i++)
        {
            int idx=queries[i][0];
            while(idx<=queries[i][1])
            {
                long num=nums[idx];
                num=num*queries[i][3]%MOD;
                nums[idx]=(int)num;
                idx+=queries[i][2];
            }
        }
        int r=0;
        for(int i=0;i<nums.length;i++)
            r^=nums[i];
        return r;
    }
}