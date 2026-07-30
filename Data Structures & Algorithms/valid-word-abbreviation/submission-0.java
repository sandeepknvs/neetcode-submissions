class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int i = 0;
        int j = 0;

        while( i < word.length() && j < abbr.length())
        {
            char a_c = abbr.charAt(j);
            char w_c = word.charAt(i);
            if(Character.isDigit(a_c))
            {
                if(a_c == '0')
                {
                    return false;
                }
                
                    int count = 0;
                    while(j < abbr.length() && Character.isDigit(abbr.charAt(j)))
                    {
                        count = count * 10 + (abbr.charAt(j) - '0');
                        j++;
                    }
                    i = i+ count;
            }
            else
            {
                if(w_c != a_c)
                {
                    return false;
                }
                i = i+1;
                j = j+1;
            }


        }
        return i == word.length() && j == abbr.length();
    }
}