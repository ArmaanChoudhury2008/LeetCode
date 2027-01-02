class Solution {
public:
    int secondHighest(string s)
    {
        int size = s.length();
        int copy[size];
        int count = 0;
        for(int i = 0; i < s.length() ; i++)
        {
            if(s[i]>='0' && s[i]<='9')
            {
                copy[count] = s[i] - '0';
                count++;
            }
        } 
        int largest = copy[0];
        int second_largest = -1;
        for(int i = 1 ; i < count ; i++) 
        {
            if(copy[i] > largest)
            {
                second_largest = largest;
                largest = copy[i];
            }
            else if(copy[i] > second_largest && copy[i] < largest)
            {
                second_largest = copy[i];
            }
        }
        return second_largest;
        
    }
};