class Solution {
    public int mirrorFrequency(String s) 
    {
        int f[]=new int[128];
        for(int i=0;i<s.length();i++)
            f[s.charAt(i)]++;
        int c=0;
        for(char i='a';i<='m';i++)
            {
                char mirror=(char)('z'-(i-'a'));
                c+=Math.abs(f[i]-f[mirror]);
            }
        for(char i='0';i<='4';i++)
            {
                char mirror=(char)('9'-(i-'0'));
                c+=Math.abs(f[i]-f[mirror]);
            }
        return c;
    }
}