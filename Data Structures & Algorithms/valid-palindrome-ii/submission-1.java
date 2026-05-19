class Solution {
    public boolean isPalindrome(int i, int j, String s)
    {
        while(i < j)
        {
            if(s.charAt(i) != s.charAt(j))
            {
                return false;
            }
            else
            {
                i++;
                j--;
            
            }
        }
        return true;
    }

    public boolean validPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        
        while(i < j)
        {
        int left = s.charAt(i);
        int right = s.charAt(j);

            if(left != right)
            {
                return isPalindrome(i+1, j, s) ||  isPalindrome(i,j-1,s);
            }
            else
            {
                i++;
                j--;
            }
            
        }
        return true;
    }
}