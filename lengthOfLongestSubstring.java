class Solution 
{
    public int lengthOfLongestSubstring(String s) 
    {
        int left = 0, max = 0;
        int n = s.length();

        Map<Character, Integer> mp = new HashMap<>();

        for (int right = 0; right < n; right++) 
        {
            char currentChar = s.charAt(right);

            if (mp.containsKey(currentChar)) 
            {
                left = Math.max(mp.get(currentChar) + 1, left);
            }

            mp.put(currentChar, right);

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}
