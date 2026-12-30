class Solution {
    public int romanToInt(String s) 
    {
        int t=0;
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='I')
                t+=1;
            else if(c=='V')
                t+=5;
            else if(c=='X')
                t+=10;
            else if(c=='L')
                t+=50;
            else if(c=='C')
                t+=100;
            else if(c=='D')
                t+=500;
            else if(c=='M')
                t+=1000;
            else
                continue;
            if(i!=0)
            {
                char prev=s.charAt(i-1);
                if(prev=='I')
                {
                    if(c=='V')
                        t=t-5-1+4;
                    else if(c=='X')
                        t=t-10-1+9;
                }
                if(prev=='X')
                {
                    if(c=='L')
                        t=t-50-10+40;
                    else if(c=='C')
                        t=t-100-10+90;
                }
                if(prev=='C')
                {
                    if(c=='D')
                        t=t-500-100+400;
                    else if(c=='M')
                        t=t-1000-100+900;
                }
            }
        }
        return t;
    }
}