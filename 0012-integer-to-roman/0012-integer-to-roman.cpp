class Solution {
public:
    string intToRoman(int num) 
    {
        int th = num / 1000;
        int h = (num / 100) - th * 10;
        int t = (num / 10) - th * 100 - h * 10;
        int o = num % 10;

        string roman = "";

        for(int i = 0; i < th; i++)
        {
            roman += "M";
        }

        if(h != 4 && h != 9)
        {
            if(h >= 5)
            {
                roman += "D";
                for(int i = 0; i < h - 5; i++)
                    roman += "C";
            }
            else
            {
                for(int i = 0; i < h; i++)
                    roman += "C";
            }
        }
        else if(h == 4)
        {
            roman += "CD";
        }
        else
        {
            roman += "CM";
        }

        if(t != 4 && t != 9)
        {
            if(t >= 5)
            {
                roman += "L";
                for(int i = 0; i < t - 5; i++)
                    roman += "X";
            }
            else
            {
                for(int i = 0; i < t; i++)
                    roman += "X";
            }
        }
        else if(t == 4)
        {
            roman += "XL";
        }
        else
        {
            roman += "XC";
        }

        if(o != 4 && o != 9)
        {
            if(o >= 5)
            {
                roman += "V";
                for(int i = 0; i < o - 5; i++)
                    roman += "I";
            }
            else
            {
                for(int i = 0; i < o; i++)
                    roman += "I";
            }
        }
        else if(o == 4)
        {
            roman += "IV";
        }
        else
        {
            roman += "IX";
        }

        return roman;
    }
};