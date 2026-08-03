class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
        {
            return false;
        }
        else
        {
            Map<Character, Integer> hm = new HashMap<>();
            for (char c: s.toCharArray())
            {
                hm.put(c, hm.getOrDefault(c,0)+1);
            }
            for (char c: t.toCharArray())
            {
                hm.put(c, hm.getOrDefault(c,0)-1);
            }

            for(int value:hm.values())
            {
                if(value!= 0)
                {
                    return false;
                }
            }

        }
        return true;
    }
}
